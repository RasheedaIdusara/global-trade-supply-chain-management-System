package lk.globaltrade.dto;

import java.io.Serializable;

public class CarrierResponseDTO implements Serializable {

    private int carrierId;
    private String carrierName;

    public CarrierResponseDTO() {
    }

    public CarrierResponseDTO(
            int carrierId,
            String carrierName
    ) {
        this.carrierId = carrierId;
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
