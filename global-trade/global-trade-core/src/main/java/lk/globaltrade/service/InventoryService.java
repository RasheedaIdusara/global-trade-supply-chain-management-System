package lk.globaltrade.service;

import lk.globaltrade.dto.InventoryResponseDTO;
import lk.globaltrade.entity.Inventory;

import java.util.List;

public interface InventoryService {

    List<InventoryResponseDTO> getInventoryByWarehouse(
            String warehouseCode
    );

}
