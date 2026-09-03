package lk.globaltrade.servicebeans;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lk.globaltrade.dto.InventoryResponseDTO;
import lk.globaltrade.entity.Inventory;
import lk.globaltrade.service.InventoryService;

import java.util.List;


@Stateless
public class InventoryServiceBean implements InventoryService {

    @PersistenceContext
    private EntityManager em;


    @Override
    public List<InventoryResponseDTO> getInventoryByWarehouse(String warehouseCode) {

        List<Inventory> inventoryList =
                em.createQuery(
                                "SELECT i FROM Inventory i " +
                                        "JOIN FETCH i.product " +
                                        "JOIN FETCH i.warehouse " +
                                        "WHERE i.warehouse.warehouseCode = :warehouseCode",
                                Inventory.class
                        )
                        .setParameter("warehouseCode", warehouseCode)
                        .getResultList();

        return inventoryList.stream()
                .map(i -> new InventoryResponseDTO(
                        i.getInventoryId(),
                        i.getWarehouse().getWarehouseCode(),
                        i.getProduct().getProductCode(),
                        i.getProduct().getProductName(),
                        i.getQuantityLevel(),
                        i.getReorderLevel(),
                        i.getLastUpdated()
                ))
                .toList();

    }
}
