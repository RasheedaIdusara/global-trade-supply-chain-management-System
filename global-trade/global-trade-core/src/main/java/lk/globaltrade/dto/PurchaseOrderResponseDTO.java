package lk.globaltrade.dto;

import java.time.LocalDate;

public class PurchaseOrderResponseDTO {

    private String purchaseOrderCode;
    private String supplierCode;
    private LocalDate orderDate;
    private String status;

    public PurchaseOrderResponseDTO() {
    }

    public PurchaseOrderResponseDTO(
            String purchaseOrderCode,
            String supplierCode,
            LocalDate orderDate,
            String status
    ) {
        this.purchaseOrderCode = purchaseOrderCode;
        this.supplierCode = supplierCode;
        this.orderDate = orderDate;
        this.status = status;
    }

    public String getPurchaseOrderCode() {
        return purchaseOrderCode;
    }

    public void setPurchaseOrderCode(String purchaseOrderCode) {
        this.purchaseOrderCode = purchaseOrderCode;
    }

    public String getSupplierCode() {
        return supplierCode;
    }

    public void setSupplierCode(String supplierCode) {
        this.supplierCode = supplierCode;
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDate orderDate) {
        this.orderDate = orderDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

}
