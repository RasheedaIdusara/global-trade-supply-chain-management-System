package lk.globaltrade.jms;

import jakarta.ejb.ActivationConfigProperty;
import jakarta.ejb.MessageDriven;
import jakarta.jms.JMSException;
import jakarta.jms.Message;
import jakarta.jms.MessageListener;
import lk.globaltrade.dto.CustomsEmailDTO;
import lk.globaltrade.util.Mail;

@MessageDriven(
        activationConfig = {

                @ActivationConfigProperty(
                        propertyName = "destinationLookup",
                        propertyValue = "jms/CustomsAlertQueue"
                ),

                @ActivationConfigProperty(
                        propertyName = "destinationType",
                        propertyValue = "jakarta.jms.Queue"
                )
        }
)
public class CustomsEmailMDB implements MessageListener {

    @Override
    public void onMessage(Message message) {

        try {

            CustomsEmailDTO dto =
                    message.getBody(
                            CustomsEmailDTO.class
                    );

            sendEmail(dto);

        } catch (JMSException e) {

            throw new RuntimeException(e);

        }

    }

    private void sendEmail(
            CustomsEmailDTO dto
    ) {

        String subject =
                "GlobalTrade Customs Deadline Alert";

        String html =
                "<h2>Customs Deadline Alert</h2>"

                        + "<p>Hello,</p>"

                        + "<p>A customs process has reached "
                        + "its deadline and requires attention.</p>"

                        + "<hr>"

                        + "<p><b>Customs ID:</b> "
                        + dto.getCustomsId()
                        + "</p>"

                        + "<p><b>Shipment Code:</b> "
                        + dto.getShipmentCode()
                        + "</p>"

                        + "<p><b>Customs Status:</b> "
                        + dto.getCustomsStatus()
                        + "</p>"

                        + "<p><b>Declaration Date:</b> "
                        + dto.getDeclarationDate()
                        + "</p>"

                        + "<p><b>Deadline:</b> "
                        + dto.getDeadline()
                        + "</p>"

                        + "<hr>"

                        + "<p>Please review this customs process "
                        + "and take the necessary action.</p>"

                        + "<p>Generated automatically by "
                        + "GlobalTrade Supply Chain System.</p>";

        Mail.sendMail(
                dto.getEmail(),
                subject,
                html
        );
    }

}
