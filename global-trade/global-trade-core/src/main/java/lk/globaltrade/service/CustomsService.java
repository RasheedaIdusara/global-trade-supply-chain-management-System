package lk.globaltrade.service;

import lk.globaltrade.entity.Customs;
import lk.globaltrade.entity.Shipment;

import java.util.List;

public interface CustomsService {

    List<Customs> getAllCustoms();

    void updateCustomsStatus(
            Integer customsId,
            String status
    );

    List<Shipment> getCustomsShipments();

    void addToCustoms(String shipmentCode);

    void checkCustomsDeadlines();

}
