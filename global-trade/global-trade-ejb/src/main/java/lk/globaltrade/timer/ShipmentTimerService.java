package lk.globaltrade.timer;

import jakarta.ejb.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lk.globaltrade.dto.ShipmentEmailDTO;
import lk.globaltrade.entity.Shipment;
import lk.globaltrade.enums.ShipmentStatus;
import lk.globaltrade.jms.ShipmentEmailProducer;
import lk.globaltrade.service.ShipmentService;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Singleton
public class ShipmentTimerService {

    @PersistenceContext
    private EntityManager em;

    @EJB
    private ShipmentEmailProducer shipmentEmailProducer;

    @EJB
    private ShipmentService shipmentService;


    @Schedule(
            hour = "8",
            minute = "0",
            second = "0",
            persistent = false
    )
    @TransactionAttribute(
            TransactionAttributeType.REQUIRED
    )
    public void monitorShipments() {

        System.out.println(
                "======================================"
        );

        System.out.println(
                "Shipment Timer Service started..."
        );


        List<Shipment> shipments =
                em.createQuery(
                                """
                                SELECT s
                                FROM Shipment s
                                WHERE s.status = :status
                                """,
                                Shipment.class
                        )
                        .setParameter(
                                "status",
                                ShipmentStatus.IN_TRANSIT
                        )
                        .getResultList();


        System.out.println(
                "Active IN_TRANSIT shipments: "
                        + shipments.size()
        );


        LocalDate today =
                LocalDate.now();


        for (Shipment shipment : shipments) {

            String shipmentCode =
                    shipment.getShipmentCode();


            long daysInTransit =
                    ChronoUnit.DAYS.between(
                            shipment.getShipmentDate(),
                            today
                    );


            System.out.println(
                    "Monitoring shipment: "
                            + shipmentCode
                            + " | Days: "
                            + daysInTransit
            );


            /*
             * Check delayed shipment
             */

            if (daysInTransit > 3) {

                System.out.println(
                        "DELAYED SHIPMENT DETECTED: "
                                + shipmentCode
                );

                String logisticMangerEmail = shipmentService.getLogisticMangerEmail();


                ShipmentEmailDTO dto =
                        new ShipmentEmailDTO(

                                logisticMangerEmail,

                                shipmentCode,

                                shipment.getStatus()
                                        .name(),

                                shipment.getShipmentDate()
                                        .toString()
                        );


                shipmentEmailProducer
                        .sendShipmentAlert(dto);


                System.out.println(
                        "Shipment alert sent to JMS queue: "
                                + shipmentCode
                );
            }
        }


        System.out.println(
                "Shipment Timer Service completed."
        );

        System.out.println(
                "======================================"
        );
    }

}
