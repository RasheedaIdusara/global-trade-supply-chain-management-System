package lk.globaltrade.dto;

import java.io.Serializable;

public class ShipmentRequestDTO implements Serializable {

    private String purchaseOrderCode;
    private int carrierId;


    public ShipmentRequestDTO() {
    }


    public String getPurchaseOrderCode() {
        return purchaseOrderCode;
    }

    public void setPurchaseOrderCode(String purchaseOrderCode) {
        this.purchaseOrderCode = purchaseOrderCode;
    }


    public int getCarrierId() {
        return carrierId;
    }

    public void setCarrierId(int carrierId) {
        this.carrierId = carrierId;
    }

}
