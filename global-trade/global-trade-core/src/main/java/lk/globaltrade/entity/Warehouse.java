package lk.globaltrade.entity;

import jakarta.persistence.*;

import java.io.Serializable;
@Entity
@Table(name = "warehouse")
public class Warehouse implements Serializable {


    @Id
    @Column(length = 10)
    private String warehouseCode;

    @Column(nullable = false, length = 45)
    private String warehouseName;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "warehouse_country", nullable = false)
    private Country country;

    @Column(nullable = false, length = 45)
    private String location;

    @Column(nullable = false, length = 10)
    private String status;

    public Warehouse() {
    }

    public Warehouse(
            String warehouseCode,
            String warehouseName,
            Country country,
            String location,
            String status
    ) {
        this.warehouseCode = warehouseCode;
        this.warehouseName = warehouseName;
        this.country = country;
        this.location = location;
        this.status = status;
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

    public Country getCountry() {
        return country;
    }

    public void setCountry(Country country) {
        this.country = country;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

}
