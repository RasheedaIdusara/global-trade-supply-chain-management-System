package lk.globaltrade.service;

import jakarta.ejb.Local;
import lk.globaltrade.entity.Warehouse;

import java.util.List;

@Local
public interface WarehouseService {

    void addWarehouse(Warehouse warehouse);

    List<Warehouse> getAllWarehouses();

    Warehouse getWarehouse(String warehouseCode);

}
