package lk.globaltrade.entity;

import jakarta.persistence.*;
import lk.globaltrade.enums.ShipmentStatus;

import java.io.Serializable;
import java.time.LocalDate;

@Entity
@Table(
        name = "shipments",
        uniqueConstraints = {
                @UniqueConstraint(
                        columnNames = "shipment_code"
                )
        }
)
public class Shipment implements Serializable {
    @Id
    @Column(
            name = "shipment_code",
            length = 10
    )
    private String shipmentCode;


    // =========================================
    // PURCHASE ORDER
    // =========================================

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "purchase_order_code",
            nullable = false
    )
    private PurchaseOrder purchaseOrder;


    // =========================================
    // DESTINATION WAREHOUSE
    // =========================================

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "warehouse_code",
            referencedColumnName = "warehousecode",
            nullable = false
    )
    private Warehouse warehouse;


    // =========================================
    // CARRIER
    // =========================================

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "carrier_id",
            nullable = false
    )
    private Carrier carrier;


    // =========================================
    // SHIPMENT DATE
    // =========================================

    @Column(
            name = "shipment_date",
            nullable = false
    )
    private LocalDate shipmentDate;


    // =========================================
    // STATUS
    // =========================================

    @Enumerated(EnumType.STRING)
    @Column(
            nullable = false,
            length = 30
    )
    private ShipmentStatus status;


    public Shipment() {
    }


    public Shipment(
            String shipmentCode,
            PurchaseOrder purchaseOrder,
            Warehouse warehouse,
            Carrier carrier,
            LocalDate shipmentDate,
            ShipmentStatus status
    ) {

        this.shipmentCode = shipmentCode;
        this.purchaseOrder = purchaseOrder;
        this.warehouse = warehouse;
        this.carrier = carrier;
        this.shipmentDate = shipmentDate;
        this.status = status;
    }


    public String getShipmentCode() {
        return shipmentCode;
    }

    public void setShipmentCode(String shipmentCode) {
        this.shipmentCode = shipmentCode;
    }


    public PurchaseOrder getPurchaseOrder() {
        return purchaseOrder;
    }

    public void setPurchaseOrder(PurchaseOrder purchaseOrder) {
        this.purchaseOrder = purchaseOrder;
    }


    public Warehouse getWarehouse() {
        return warehouse;
    }

    public void setWarehouse(Warehouse warehouse) {
        this.warehouse = warehouse;
    }


    public Carrier getCarrier() {
        return carrier;
    }

    public void setCarrier(Carrier carrier) {
        this.carrier = carrier;
    }


    public LocalDate getShipmentDate() {
        return shipmentDate;
    }

    public void setShipmentDate(LocalDate shipmentDate) {
        this.shipmentDate = shipmentDate;
    }


    public ShipmentStatus getStatus() {
        return status;
    }

    public void setStatus(ShipmentStatus status) {
        this.status = status;
    }

}
