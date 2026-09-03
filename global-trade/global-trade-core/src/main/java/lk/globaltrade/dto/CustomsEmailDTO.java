package lk.globaltrade.dto;

import java.io.Serializable;

public class CustomsEmailDTO implements Serializable {

    private String email;
    private int customsId;
    private String shipmentCode;
    private String customsStatus;
    private String declarationDate;
    private String deadline;

    public CustomsEmailDTO(){
    }

    public CustomsEmailDTO(
            String email,
            int customsId,
            String shipmentCode,
            String customsStatus,
            String declarationDate,
            String deadline
    ) {
        this.email = email;
        this.customsId = customsId;
        this.shipmentCode = shipmentCode;
        this.customsStatus = customsStatus;
        this.declarationDate = declarationDate;
        this.deadline = deadline;
    }

    public String getEmail() {
        return email;
    }

    public int getCustomsId() {
        return customsId;
    }

    public String getShipmentCode() {
        return shipmentCode;
    }

    public String getCustomsStatus() {
        return customsStatus;
    }

    public String getDeclarationDate() {
        return declarationDate;
    }

    public String getDeadline() {
        return deadline;
    }


}
