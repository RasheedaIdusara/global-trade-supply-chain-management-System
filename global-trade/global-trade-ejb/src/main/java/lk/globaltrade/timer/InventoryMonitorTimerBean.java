package lk.globaltrade.timer;

import jakarta.annotation.PostConstruct;
import jakarta.ejb.EJB;
import jakarta.ejb.Schedule;
import jakarta.ejb.Singleton;
import jakarta.ejb.Startup;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lk.globaltrade.dto.LowStockEmailDTO;
import lk.globaltrade.entity.Inventory;
import lk.globaltrade.jms.LowStockEmailProducer;
import lk.globaltrade.service.SupplierPerformanceService;
import lk.globaltrade.service.SupplierService;

import java.util.List;

@Singleton
@Startup
public class InventoryMonitorTimerBean {

    @PersistenceContext
    private EntityManager em;

    @EJB
    private SupplierPerformanceService supplierPerformanceService;

    @EJB
    private LowStockEmailProducer lowStockEmailProducer;

    @PostConstruct
    public void init() {

        System.out.println(
                "Inventory Monitor Timer initialized."
        );
    }

    @Schedule(
            hour = "*",
            minute = "0",
            second = "0",
            persistent = false
    )
    public void checkInventory() {

        System.out.println(
                "======================================"
        );

        System.out.println(
                "Inventory Timer Started"
        );

        System.out.println(
                "Checking inventory for low stock..."
        );


        List<Inventory> lowStockItems =
                em.createQuery(
                                """
                                SELECT i
                                FROM Inventory i
                                JOIN FETCH i.product
                                JOIN FETCH i.warehouse
                                WHERE i.quantityLevel <= i.reorderLevel
                                """,
                                Inventory.class
                        )
                        .getResultList();


        if (lowStockItems.isEmpty()) {

            System.out.println(
                    "No low-stock inventory found."
            );

        } else {

            System.out.println(
                    "Low-stock items found: "
                            + lowStockItems.size()
            );


            for (Inventory inventory : lowStockItems) {

                System.out.println(
                        "Product: "
                                + inventory
                                .getProduct()
                                .getProductName()
                );

                System.out.println(
                        "Warehouse: "
                                + inventory
                                .getWarehouse()
                                .getWarehouseCode()
                );

                System.out.println(
                        "Current Stock: "
                                + inventory
                                .getQuantityLevel()
                );

                System.out.println(
                        "Reorder Level: "
                                + inventory
                                .getReorderLevel()
                );

                System.out.println(
                        "LOW STOCK DETECTED!"
                );

                // =========================================
                // CREATE EMAIL DTO
                // =========================================

                String adminEmail = supplierPerformanceService.getAdminEmail();

                LowStockEmailDTO dto =
                        new LowStockEmailDTO(
                                adminEmail,
                                inventory.getWarehouse()
                                        .getWarehouseCode(),
                                inventory.getProduct()
                                        .getProductCode(),
                                inventory.getProduct()
                                        .getProductName(),
                                inventory.getQuantityLevel(),
                                inventory.getReorderLevel()
                        );


                // =========================================
                // SEND JMS MESSAGE
                // =========================================

                lowStockEmailProducer
                        .sendLowStockEmail(dto);

            }
        }


        System.out.println(
                "Inventory Timer Finished"
        );

        System.out.println(
                "======================================"
        );
    }

}
