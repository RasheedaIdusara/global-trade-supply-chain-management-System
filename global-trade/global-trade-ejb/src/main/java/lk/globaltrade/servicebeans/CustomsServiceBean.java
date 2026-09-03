package lk.globaltrade.servicebeans;

import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import jakarta.ejb.TransactionAttribute;
import jakarta.ejb.TransactionAttributeType;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lk.globaltrade.annotation.Audited;
import lk.globaltrade.context.AuditContext;
import lk.globaltrade.dto.CustomsEmailDTO;
import lk.globaltrade.entity.*;
import lk.globaltrade.enums.CustomsStatus;
import lk.globaltrade.enums.ShipmentStatus;
import lk.globaltrade.jms.CustomsEmailProducer;
import lk.globaltrade.service.CustomsService;
import lk.globaltrade.service.SupplierPerformanceService;
import lk.globaltrade.service.SupplierService;

import java.time.LocalDate;
import java.util.List;

@Stateless
public class CustomsServiceBean implements CustomsService {

    @PersistenceContext
    private EntityManager em;

    @Inject
    private AuditContext auditContext;

    @EJB
    private CustomsEmailProducer customsEmailProducer;

    @EJB
    private SupplierPerformanceService supplierPerformanceService;

    @Override
    @TransactionAttribute(
            TransactionAttributeType.SUPPORTS
    )
    public List<Customs> getAllCustoms() {
        return em.createQuery(
                """
                        SELECT c
                        FROM Customs c
                        JOIN FETCH c.shipment
                        ORDER BY c.customsId
                        """,
                Customs.class
        ).getResultList();
    }

    @Override
    @Audited
    @TransactionAttribute(
            TransactionAttributeType.REQUIRED
    )
    public void updateCustomsStatus(Integer customsId, String status) {

        Customs customs =
                em.find(
                        Customs.class,
                        customsId
                );

        if (customs == null) {

            throw new IllegalArgumentException(
                    "Customs record not found: "
                            + customsId
            );
        }

        CustomsStatus newStatus;

        try {

            newStatus =
                    CustomsStatus.valueOf(status);

        } catch (IllegalArgumentException e) {

            throw new IllegalArgumentException(
                    "Invalid customs status: "
                            + status
            );
        }


        // =========================================
        // PREVIOUS STATUS
        // =========================================

        CustomsStatus previousStatus =
                customs.getCustomsStatus();


        // =========================================
        // UPDATE CUSTOMS STATUS
        // =========================================

        customs.setCustomsStatus(
                newStatus
        );


        // =========================================
        // IF CUSTOMS IS CLEARED
        // ADD SHIPMENT PRODUCTS TO INVENTORY
        // =========================================

        if (
                newStatus == CustomsStatus.CLEARED
                        &&
                        previousStatus != CustomsStatus.CLEARED
        ) {

            addShipmentToInventory(
                    customs.getShipment()
            );
        }


        // =========================================
        // AUDIT
        // =========================================

        auditContext.setAction(
                "UPDATE_CUSTOMS_STATUS"
        );

        auditContext.setDescription(
                "Updated customs " +
                        customsId +
                        " status from " +
                        previousStatus +
                        " to " +
                        newStatus
        );


    }

    @Override
    @TransactionAttribute(
            TransactionAttributeType.SUPPORTS
    )
    public List<Shipment> getCustomsShipments() {

        return em.createQuery(
                        """
                                SELECT s
                                FROM Shipment s
                                JOIN FETCH s.purchaseOrder
                                JOIN FETCH s.warehouse
                                JOIN FETCH s.carrier
                                WHERE s.status = :status
                                AND NOT EXISTS (
                                    SELECT c
                                    FROM Customs c
                                    WHERE c.shipment = s
                                )
                                ORDER BY s.shipmentCode
                                """,
                        Shipment.class
                )
                .setParameter(
                        "status",
                        ShipmentStatus.CUSTOMS
                )
                .getResultList();

    }

    @Override
    @Audited
    @TransactionAttribute(
            TransactionAttributeType.REQUIRED
    )
    public void addToCustoms(String shipmentCode) {

        Shipment shipment =
                em.find(
                        Shipment.class,
                        shipmentCode
                );

        if (shipment == null) {

            throw new IllegalArgumentException(
                    "Shipment not found: " + shipmentCode
            );
        }


        // Shipment must be in CUSTOMS status

        if (shipment.getStatus()
                != ShipmentStatus.CUSTOMS) {

            throw new IllegalArgumentException(
                    "Shipment is not ready for customs."
            );
        }


        // Check whether already added

        Long count =
                em.createQuery(
                                """
                                        SELECT COUNT(c)
                                        FROM Customs c
                                        WHERE c.shipment = :shipment
                                        """,
                                Long.class
                        )
                        .setParameter(
                                "shipment",
                                shipment
                        )
                        .getSingleResult();


        if (count > 0) {

            throw new IllegalArgumentException(
                    "Shipment is already added to customs."
            );
        }


        Customs customs =
                new Customs(
                        shipment,
                        "DOC-" + shipmentCode,
                        java.time.LocalDate.now(),
                        lk.globaltrade.enums.CustomsStatus.PENDING,
                        0.0,
                        "Customs processing required."
                );


        em.persist(customs);


        // =========================================
        // AUDIT
        // =========================================

        auditContext.setAction(
                "ADD_SHIPMENT_TO_CUSTOMS"
        );

        auditContext.setDescription(
                "Added shipment " +
                        shipmentCode +
                        " to customs processing."
        );

    }

    @Override
    public void checkCustomsDeadlines() {

        LocalDate today = LocalDate.now();

        List<Customs> customsList = em.createQuery(
                        "SELECT c FROM Customs c " +
                                "JOIN FETCH c.shipment " +
                                "WHERE c.customsStatus <> :status",
                        Customs.class
                )
                .setParameter("status", CustomsStatus.CLEARED)
                .getResultList();

        for (Customs customs : customsList) {

            LocalDate deadline =
                    customs.getDeclarationDate().plusDays(3);

            if (!today.isBefore(deadline)) {

                System.out.println(
                        "Customs deadline reached: "
                                + customs.getCustomsId()
                );



                // Next step:
                // Send JMS alert

                CustomsEmailDTO dto =
                        new CustomsEmailDTO(
                                supplierPerformanceService.getAdminEmail(),
                                customs.getCustomsId(),
                                customs.getShipment().getShipmentCode(),
                                customs.getCustomsStatus().name(),
                                customs.getDeclarationDate().toString(),
                                deadline.toString()
                        );

                customsEmailProducer.sendCustomsAlert(dto);
            }

        }

    }

    private void addShipmentToInventory(
            Shipment shipment
    ) {

        if (shipment == null) {

            throw new IllegalArgumentException(
                    "Shipment not found."
            );
        }


        // =========================================
        // GET DESTINATION WAREHOUSE
        // =========================================

        Warehouse warehouse =
                shipment.getWarehouse();

        if (warehouse == null) {

            throw new IllegalArgumentException(
                    "Shipment warehouse not found."
            );
        }


        // =========================================
        // GET PURCHASE ORDER
        // =========================================

        PurchaseOrder purchaseOrder =
                shipment.getPurchaseOrder();

        if (purchaseOrder == null) {

            throw new IllegalArgumentException(
                    "Purchase order not found for shipment."
            );
        }


        // =========================================
        // GET PURCHASE ORDER ITEMS
        // =========================================

        List<PurchaseOrderItem> items =
                purchaseOrder.getItems();


        if (items == null || items.isEmpty()) {

            throw new IllegalArgumentException(
                    "No products found in purchase order."
            );
        }


        // =========================================
        // PROCESS EACH PRODUCT
        // =========================================

        for (PurchaseOrderItem item : items) {

            Product product =
                    item.getProduct();

            int orderedQuantity =
                    item.getQuantity();


            if (product == null) {

                throw new IllegalArgumentException(
                        "Product not found in purchase order."
                );
            }


            if (orderedQuantity <= 0) {

                throw new IllegalArgumentException(
                        "Invalid product quantity."
                );
            }


            // =========================================
            // FIND EXISTING INVENTORY
            // =========================================

            Inventory inventory =
                    em.createQuery(
                                    """
                                            SELECT i
                                            FROM Inventory i
                                            WHERE i.warehouse = :warehouse
                                            AND i.product = :product
                                            """,
                                    Inventory.class
                            )
                            .setParameter(
                                    "warehouse",
                                    warehouse
                            )
                            .setParameter(
                                    "product",
                                    product
                            )
                            .getResultStream()
                            .findFirst()
                            .orElse(null);


            // =========================================
            // EXISTING INVENTORY
            // =========================================

            if (inventory != null) {

                inventory.setQuantityLevel(
                        inventory.getQuantityLevel()
                                + orderedQuantity
                );

            }


            // =========================================
            // NEW INVENTORY
            // =========================================

            else {

                Inventory newInventory =
                        new Inventory(
                                warehouse,
                                product,
                                orderedQuantity,
                                10
                        );

                em.persist(
                        newInventory
                );
            }
        }

        shipment.setStatus(
                ShipmentStatus.DELIVERED
        );
    }
}
