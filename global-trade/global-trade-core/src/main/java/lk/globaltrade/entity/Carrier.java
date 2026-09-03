package lk.globaltrade.entity;

import jakarta.persistence.*;

import java.io.Serializable;

@Entity
@Table(name = "carriers")
public class Carrier implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int carrierId;

    @Column(
            nullable = false,
            unique = true,
            length = 100
    )
    private String carrierName;


    public Carrier() {
    }


    public Carrier(String carrierName) {
        this.carrierName = carrierName;
    }


    public int getCarrierId() {
        return carrierId;
    }

    public void setCarrierId(int carrierId) {
        this.carrierId = carrierId;
    }


    public String getCarrierName() {
        return carrierName;
    }

    public void setCarrierName(String carrierName) {
        this.carrierName = carrierName;
    }

}
