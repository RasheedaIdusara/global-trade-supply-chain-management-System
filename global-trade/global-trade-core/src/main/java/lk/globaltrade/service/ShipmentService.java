package lk.globaltrade.service;

import lk.globaltrade.dto.CarrierResponseDTO;
import lk.globaltrade.entity.Shipment;

import java.util.List;

public interface ShipmentService {

    List<CarrierResponseDTO> getAllCarriers();

    List<Shipment> getAllShipments();

    void updateShipmentStatus(
            String shipmentCode,
            String status
    );

    String getLogisticMangerEmail();



}
