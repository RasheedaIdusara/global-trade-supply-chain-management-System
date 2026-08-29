package lk.globaltrade.servicebeans;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lk.globaltrade.entity.Warehouse;
import lk.globaltrade.service.WarehouseService;

import java.util.List;

@Stateless
public class WarehouseServiceBean implements WarehouseService {

    @PersistenceContext
    private EntityManager em;

    @Override
    public void addWarehouse(Warehouse warehouse) {

        em.persist(warehouse);

    }

    @Override
    public List<Warehouse> getAllWarehouses() {

        return em.createQuery(
                "SELECT w FROM Warehouse w",
                Warehouse.class
        ).getResultList();

    }

    @Override
    public Warehouse getWarehouse(String warehouseCode) {

        return em.find(
                Warehouse.class,
                warehouseCode
        );

    }
}
