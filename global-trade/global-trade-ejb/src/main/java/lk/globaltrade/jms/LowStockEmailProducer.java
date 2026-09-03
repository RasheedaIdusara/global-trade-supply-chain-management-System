package lk.globaltrade.jms;

import jakarta.annotation.Resource;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.jms.JMSContext;
import jakarta.jms.Queue;
import lk.globaltrade.dto.LowStockEmailDTO;

@Stateless
public class LowStockEmailProducer {

    @Inject
    private JMSContext jmsContext;

    @Resource(lookup = "jms/LowStockQueue")
    private Queue lowStockQueue;

    public void sendLowStockEmail(
            LowStockEmailDTO dto
    ) {

        jmsContext
                .createProducer()
                .send(
                        lowStockQueue,
                        dto
                );

    }

}
