package lk.globaltrade.servicebeans;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lk.globaltrade.entity.Warehouse;
import lk.globaltrade.enums.WarehouseStatus;
import lk.globaltrade.service.WarehouseService;

import java.util.List;

@Stateless
public class WarehouseServiceBean implements WarehouseService {

    @PersistenceContext
    private EntityManager em;

    @Override
    public void addWarehouse(Warehouse warehouse) {

        String warehouseCode =
                generateWarehouseCode();

        warehouse.setWarehouseCode(
                warehouseCode
        );

        warehouse.setStatus(WarehouseStatus.ACTIVE);

        em.persist(warehouse);

    }

    @Override
    public List<Warehouse> getAllWarehouses() {

        return em.createQuery(
                "SELECT w FROM Warehouse w " +
                        "JOIN FETCH w.country",
                Warehouse.class
        ).getResultList();

    }

    @Override
    public Warehouse getWarehouse(String warehouseCode) {

        return em.createQuery(
                        "SELECT w FROM Warehouse w " +
                                "JOIN FETCH w.country " +
                                "WHERE w.warehouseCode = :warehouseCode",
                        Warehouse.class
                )
                .setParameter("warehouseCode", warehouseCode)
                .getSingleResult();

    }

    public String generateWarehouseCode() {

        String lastCode =
                em.createQuery(
                                """
                                SELECT w.warehouseCode
                                FROM Warehouse w
                                ORDER BY w.warehouseCode DESC
                                """,
                                String.class
                        )
                        .setMaxResults(1)
                        .getResultStream()
                        .findFirst()
                        .orElse(null);


        if (lastCode == null) {

            return "WH001";
        }


        int lastNumber =
                Integer.parseInt(
                        lastCode.substring(2)
                );


        return String.format(
                "WH%03d",
                lastNumber + 1
        );
    }
}
