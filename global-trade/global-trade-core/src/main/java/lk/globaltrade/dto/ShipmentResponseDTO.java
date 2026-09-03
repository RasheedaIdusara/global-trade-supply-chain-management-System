package lk.globaltrade.dto;

import lk.globaltrade.enums.ShipmentStatus;

import java.io.Serializable;
import java.time.LocalDate;

public class ShipmentResponseDTO implements Serializable {

    private String shipmentCode;
    private String purchaseOrderCode;
    private String warehouseCode;
    private String warehouseName;
    private String carrierName;
    private String shipmentDate;
    private String status;

    public ShipmentResponseDTO(

            String shipmentCode,
            String purchaseOrderCode,
            String warehouseCode,
            String warehouseName,
            String carrierName,
            String shipmentDate,
            String status
    ) {

        this.shipmentCode = shipmentCode;
        this.purchaseOrderCode = purchaseOrderCode;
        this.warehouseCode = warehouseCode;
        this.warehouseName = warehouseName;
        this.carrierName = carrierName;
        this.shipmentDate = shipmentDate;
        this.status = status;
    }

    public ShipmentResponseDTO() {}

    public String getShipmentCode() {
        return shipmentCode;
    }

    public void setShipmentCode(String shipmentCode) {
        this.shipmentCode = shipmentCode;
    }

    public String getPurchaseOrderCode() {
        return purchaseOrderCode;
    }

    public void setPurchaseOrderCode(String purchaseOrderCode) {
        this.purchaseOrderCode = purchaseOrderCode;
    }

    public String getWarehouseCode() {
        return warehouseCode;
    }

    public void setWarehouseCode(String warehouseCode) {
        this.warehouseCode = warehouseCode;
    }

    public String getWarehouseName() {
        return warehouseName;
    }

    public void setWarehouseName(String warehouseName) {
        this.warehouseName = warehouseName;
    }

    public String getCarrierName() {
        return carrierName;
    }

    public void setCarrierName(String carrierName) {
        this.carrierName = carrierName;
    }

    public String getShipmentDate() {
        return shipmentDate;
    }

    public void setShipmentDate(String shipmentDate) {
        this.shipmentDate = shipmentDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
