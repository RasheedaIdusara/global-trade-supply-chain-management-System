package lk.globaltrade.servicebeans;

import jakarta.annotation.Resource;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.jms.JMSContext;
import lk.globaltrade.dto.VendorPerformanceEmailDTO;

@Stateless
public class VendorPerformanceEmailProducer {

    @Resource(lookup = "jms/VendorPerformanceQueue")
    private jakarta.jms.Queue queue;

    @Inject
    private JMSContext jmsContext;

    public void sendPerformanceReport(
            VendorPerformanceEmailDTO dto
    ) {

        jmsContext
                .createProducer()
                .send(queue, dto);

        System.out.println(
                "Vendor performance report sent to JMS queue."
        );
    }

}
