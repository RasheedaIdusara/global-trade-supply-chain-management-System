package lk.globaltrade.dto;

import java.io.Serializable;

public class ShipmentEmailDTO implements Serializable {

    private String email;
    private String shipmentCode;
    private String status;
    private String shipmentDate;

    public ShipmentEmailDTO() {
    }

    public ShipmentEmailDTO(
            String email,
            String shipmentCode,
            String status,
            String shipmentDate
    ) {
        this.email = email;
        this.shipmentCode = shipmentCode;
        this.status = status;
        this.shipmentDate = shipmentDate;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getShipmentCode() {
        return shipmentCode;
    }

    public void setShipmentCode(String shipmentCode) {
        this.shipmentCode = shipmentCode;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getShipmentDate() {
        return shipmentDate;
    }

    public void setShipmentDate(String shipmentDate) {
        this.shipmentDate = shipmentDate;
    }

}
