package lk.globaltrade.dto;

public class SupplierProductResponseDTO {


    private int supplierProductId;
    private String supplierCode;
    private String productCode;
    private String productName;
    private int leadTimeDays;
    private Double unitPrice;


    public SupplierProductResponseDTO(
            int supplierProductId,
            String supplierCode,
            String productCode,
            String productName,
            int leadTimeDays,
            Double unitPrice
    ) {
        this.supplierProductId = supplierProductId;
        this.supplierCode = supplierCode;
        this.productCode = productCode;
        this.productName = productName;
        this.leadTimeDays = leadTimeDays;
        this.unitPrice = unitPrice;
    }


    public int getSupplierProductId() {
        return supplierProductId;
    }

    public String getSupplierCode() {
        return supplierCode;
    }

    public String getProductCode() {
        return productCode;
    }

    public String getProductName() {
        return productName;
    }

    public int getLeadTimeDays() {
        return leadTimeDays;
    }

    public Double getUnitPrice() {
        return unitPrice;
    }

}
