package lk.globaltrade.jms;

import jakarta.ejb.ActivationConfigProperty;
import jakarta.ejb.MessageDriven;
import jakarta.jms.JMSException;
import jakarta.jms.Message;
import jakarta.jms.MessageListener;
import lk.globaltrade.dto.LowStockEmailDTO;
import lk.globaltrade.util.Mail;

@MessageDriven(
        activationConfig = {

                @ActivationConfigProperty(
                        propertyName = "destinationLookup",
                        propertyValue = "jms/LowStockQueue"
                ),

                @ActivationConfigProperty(
                        propertyName = "destinationType",
                        propertyValue = "jakarta.jms.Queue"
                )

        }
)
public class LowStockEmailMDB implements MessageListener {
    @Override
    public void onMessage(Message message) {

        try {

            LowStockEmailDTO dto =
                    message.getBody(
                            LowStockEmailDTO.class
                    );

            sendEmail(dto);

        } catch (JMSException e) {

            throw new RuntimeException(e);

        }

    }

    private void sendEmail(
            LowStockEmailDTO dto
    ) {

        String subject =
                "GlobalTrade Low Stock Alert";

        String html =
                "<h2>Low Stock Alert</h2>"

                        + "<p>Hello Admin,</p>"

                        + "<p>The following inventory item "
                        + "has reached the reorder level.</p>"

                        + "<hr>"

                        + "<p><b>Warehouse:</b> "
                        + dto.getWarehouseCode()
                        + "</p>"

                        + "<p><b>Product Code:</b> "
                        + dto.getProductCode()
                        + "</p>"

                        + "<p><b>Product Name:</b> "
                        + dto.getProductName()
                        + "</p>"

                        + "<p><b>Current Quantity:</b> "
                        + dto.getQuantityLevel()
                        + "</p>"

                        + "<p><b>Reorder Level:</b> "
                        + dto.getReorderLevel()
                        + "</p>"

                        + "<hr>"

                        + "<p>Please consider replenishing "
                        + "this inventory item.</p>"

                        + "<p>Generated automatically by "
                        + "GlobalTrade Supply Chain System.</p>";


        Mail.sendMail(
                dto.getEmail(),
                subject,
                html
        );


    }
}
