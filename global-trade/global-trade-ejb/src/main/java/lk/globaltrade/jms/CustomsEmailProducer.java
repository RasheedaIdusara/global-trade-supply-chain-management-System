package lk.globaltrade.jms;

import jakarta.annotation.Resource;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.jms.JMSContext;
import jakarta.jms.Queue;
import lk.globaltrade.dto.CustomsEmailDTO;

@Stateless
public class CustomsEmailProducer {

    @Inject
    private JMSContext jmsContext;

    @Resource(lookup = "jms/CustomsAlertQueue")
    private Queue customsAlertQueue;

    public void sendCustomsAlert(
            CustomsEmailDTO dto
    ) {

        jmsContext
                .createProducer()
                .send(
                        customsAlertQueue,
                        dto
                );
    }

}
