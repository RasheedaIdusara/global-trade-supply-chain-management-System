package lk.globaltrade.jms;

import jakarta.ejb.ActivationConfigProperty;
import jakarta.ejb.MessageDriven;
import jakarta.jms.JMSException;
import jakarta.jms.Message;
import jakarta.jms.MessageListener;
import lk.globaltrade.dto.ShipmentEmailDTO;
import lk.globaltrade.util.Mail;

@MessageDriven(
        activationConfig = {

                @ActivationConfigProperty(
                        propertyName = "destinationLookup",
                        propertyValue = "jms/ShipmentAlertQueue"
                ),

                @ActivationConfigProperty(
                        propertyName = "destinationType",
                        propertyValue = "jakarta.jms.Queue"
                )
        }
)
public class ShipmentEmailMDB implements MessageListener {
    @Override
    public void onMessage(Message message) {

        try {

            ShipmentEmailDTO dto =
                    message.getBody(
                            ShipmentEmailDTO.class
                    );

            sendEmail(dto);

        } catch (JMSException e) {

            throw new RuntimeException(e);

        }

    }

    private void sendEmail(
            ShipmentEmailDTO dto
    ) {

        String subject =
                "GlobalTrade Shipment Alert - "
                        + dto.getShipmentCode();


        String html =

                "<h2>Shipment Alert</h2>"

                        + "<p>Hello Admin,</p>"

                        + "<p>A shipment status requires "
                        + "your attention.</p>"

                        + "<hr>"

                        + "<p><b>Shipment Code:</b> "
                        + dto.getShipmentCode()
                        + "</p>"

                        + "<p><b>Status:</b> "
                        + dto.getStatus()
                        + "</p>"

                        + "<p><b>Shipment Date:</b> "
                        + dto.getShipmentDate()
                        + "</p>"

                        + "<hr>"

                        + "<p>Please review the shipment "
                        + "in the GlobalTrade system.</p>"

                        + "<p>Generated automatically by "
                        + "GlobalTrade Supply Chain System.</p>";


        Mail.sendMail(
                dto.getEmail(),
                subject,
                html
        );
    }
}
