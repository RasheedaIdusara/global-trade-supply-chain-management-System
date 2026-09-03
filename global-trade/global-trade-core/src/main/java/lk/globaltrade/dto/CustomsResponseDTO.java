package lk.globaltrade.dto;

import java.io.Serializable;

public class CustomsResponseDTO implements Serializable {

    private Integer customsId;
    private String shipmentCode;
    private String customsDocument;
    private String declarationDate;
    private String customsStatus;
    private Double dutyAmount;
    private String customDescription;

    public CustomsResponseDTO() {
    }

    public CustomsResponseDTO(
            Integer customsId,
            String shipmentCode,
            String customsDocument,
            String declarationDate,
            String customsStatus,
            Double dutyAmount,
            String customDescription
    ) {
        this.customsId = customsId;
        this.shipmentCode = shipmentCode;
        this.customsDocument = customsDocument;
        this.declarationDate = declarationDate;
        this.customsStatus = customsStatus;
        this.dutyAmount = dutyAmount;
        this.customDescription = customDescription;
    }

    public Integer getCustomsId() {
        return customsId;
    }

    public String getShipmentCode() {
        return shipmentCode;
    }

    public String getCustomsDocument() {
        return customsDocument;
    }

    public String getDeclarationDate() {
        return declarationDate;
    }

    public String getCustomsStatus() {
        return customsStatus;
    }

    public Double getDutyAmount() {
        return dutyAmount;
    }

    public String getCustomDescription() {
        return customDescription;
    }


}
