package lk.globaltrade.dto;

import lk.globaltrade.service.InventoryService;

import java.io.Serializable;
import java.time.LocalDateTime;

public class InventoryResponseDTO implements Serializable {

    private int inventoryId;
    private String warehouseCode;
    private String productCode;
    private String productName;
    private int quantityLevel;
    private int reorderLevel;
    private LocalDateTime lastUpdated;

    public InventoryResponseDTO() {
    }

    public InventoryResponseDTO(
            int inventoryId,
            String warehouseCode,
            String productCode,
            String productName,
            int quantityLevel,
            int reorderLevel,
            LocalDateTime lastUpdated
    ) {
        this.inventoryId = inventoryId;
        this.warehouseCode = warehouseCode;
        this.productCode = productCode;
        this.productName = productName;
        this.quantityLevel = quantityLevel;
        this.reorderLevel = reorderLevel;
        this.lastUpdated = lastUpdated;
    }

    public int getInventoryId() {
        return inventoryId;
    }

    public String getWarehouseCode() {
        return warehouseCode;
    }

    public String getProductCode() {
        return productCode;
    }

    public String getProductName() {
        return productName;
    }

    public int getQuantityLevel() {
        return quantityLevel;
    }

    public int getReorderLevel() {
        return reorderLevel;
    }

    public LocalDateTime getLastUpdated() {
        return lastUpdated;
    }

}
