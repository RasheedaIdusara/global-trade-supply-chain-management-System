package lk.globaltrade.dto;

import java.io.Serializable;

public class LowStockEmailDTO implements Serializable {

    private String email;
    private String warehouseCode;
    private String productCode;
    private String productName;
    private int quantityLevel;
    private int reorderLevel;

    public LowStockEmailDTO() {
    }

    public LowStockEmailDTO(
            String email,
            String warehouseCode,
            String productCode,
            String productName,
            int quantityLevel,
            int reorderLevel
    ) {
        this.email = email;
        this.warehouseCode = warehouseCode;
        this.productCode = productCode;
        this.productName = productName;
        this.quantityLevel = quantityLevel;
        this.reorderLevel = reorderLevel;
    }

    public String getEmail() {
        return email;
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

}
