package lk.globaltrade.entity;

import jakarta.persistence.*;
import lk.globaltrade.enums.CustomsStatus;

import java.io.Serializable;
import java.time.LocalDate;

@Entity
@Table(name = "customs")
public class Customs implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "customs_id")
    private Integer customsId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "shipments_code",
            nullable = false
    )
    private Shipment shipment;

    @Column(
            name = "customs_document",
            length = 20,
            nullable = true
    )
    private String customsDocument;

    @Column(
            name = "declaration_date",
            nullable = false
    )
    private LocalDate declarationDate;

    @Enumerated(EnumType.STRING)
    @Column(
            name = "customs_status",
            length = 20,
            nullable = false
    )
    private CustomsStatus customsStatus;

    @Column(name = "duty_amount",nullable = true)
    private Double dutyAmount;

    @Column(
            name = "custom_description",
            length = 100,
            nullable = true
    )
    private String customDescription;


    public Customs() {
    }


    public Customs(
            Shipment shipment,
            String customsDocument,
            LocalDate declarationDate,
            CustomsStatus customsStatus,
            Double dutyAmount,
            String customDescription
    ) {
        this.shipment = shipment;
        this.customsDocument = customsDocument;
        this.declarationDate = declarationDate;
        this.customsStatus = customsStatus;
        this.dutyAmount = dutyAmount;
        this.customDescription = customDescription;
    }


    public Integer getCustomsId() {
        return customsId;
    }

    public void setCustomsId(Integer customsId) {
        this.customsId = customsId;
    }


    public Shipment getShipment() {
        return shipment;
    }

    public void setShipment(Shipment shipment) {
        this.shipment = shipment;
    }


    public String getCustomsDocument() {
        return customsDocument;
    }

    public void setCustomsDocument(String customsDocument) {
        this.customsDocument = customsDocument;
    }


    public LocalDate getDeclarationDate() {
        return declarationDate;
    }

    public void setDeclarationDate(LocalDate declarationDate) {
        this.declarationDate = declarationDate;
    }


    public CustomsStatus getCustomsStatus() {
        return customsStatus;
    }

    public void setCustomsStatus(CustomsStatus customsStatus) {
        this.customsStatus = customsStatus;
    }


    public Double getDutyAmount() {
        return dutyAmount;
    }

    public void setDutyAmount(Double dutyAmount) {
        this.dutyAmount = dutyAmount;
    }


    public String getCustomDescription() {
        return customDescription;
    }

    public void setCustomDescription(String customDescription) {
        this.customDescription = customDescription;
    }

}
