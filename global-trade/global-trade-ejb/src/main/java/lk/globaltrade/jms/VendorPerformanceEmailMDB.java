package lk.globaltrade.jms;

import jakarta.ejb.ActivationConfigProperty;
import jakarta.ejb.MessageDriven;
import jakarta.jms.JMSException;
import jakarta.jms.Message;
import jakarta.jms.MessageListener;
import lk.globaltrade.dto.VendorPerformanceEmailDTO;
import lk.globaltrade.util.Mail;

@MessageDriven(
        activationConfig = {

                @ActivationConfigProperty(
                        propertyName = "destinationLookup",
                        propertyValue = "jms/VendorPerformanceQueue"
                ),

                @ActivationConfigProperty(
                        propertyName = "destinationType",
                        propertyValue = "jakarta.jms.Queue"
                )

        }
)
public class VendorPerformanceEmailMDB implements MessageListener {

    @Override
    public void onMessage(Message message) {


        try {

            VendorPerformanceEmailDTO dto =
                    message.getBody(
                            VendorPerformanceEmailDTO.class
                    );

            sendEmail(dto);

        } catch (JMSException e) {

            throw new RuntimeException(e);

        }

    }


    private void sendEmail(
            VendorPerformanceEmailDTO dto
    ) {

        String subject =
                "GlobalTrade Monthly Vendor Performance Report";


        String html =
                "<h2>GlobalTrade Vendor Performance Report</h2>"

                        + "<p>Hello,</p>"

                        + "<p>Here is the monthly supplier performance assessment.</p>"

                        + "<hr>"

                        + "<h3>Performance Summary</h3>"

                        + "<p><b>Average Supplier Score:</b> "
                        + String.format("%.1f", dto.getAverageScore())
                        + " / 5.0</p>"

                        + "<p><b>Top Performer:</b> "
                        + dto.getTopPerformer()
                        + "</p>"

                        + "<p><b>Top Performer Score:</b> "
                        + String.format("%.1f", dto.getTopPerformerScore())
                        + " / 5.0</p>"

                        + "<hr>"

                        + "<p>Generated automatically by "
                        + "GlobalTrade Supply Chain System.</p>";


        Mail.sendMail(
                dto.getEmail(),
                subject,
                html
        );

    }


}


