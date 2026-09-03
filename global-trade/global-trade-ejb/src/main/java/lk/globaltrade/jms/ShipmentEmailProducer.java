package lk.globaltrade.jms;

import jakarta.annotation.Resource;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.jms.JMSContext;
import jakarta.jms.Queue;
import lk.globaltrade.dto.ShipmentEmailDTO;

@Stateless
public class ShipmentEmailProducer {

    @Inject
    private JMSContext jmsContext;

    @Resource(lookup = "jms/ShipmentAlertQueue")
    private Queue shipmentAlertQueue;

    public void sendShipmentAlert(
            ShipmentEmailDTO dto
    ) {

        jmsContext
                .createProducer()
                .send(
                        shipmentAlertQueue,
                        dto
                );
    }

}
