package lk.globaltrade.servicebeans;

import jakarta.ejb.Stateless;
import jakarta.ejb.TransactionAttribute;
import jakarta.ejb.TransactionAttributeType;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lk.globaltrade.annotation.Audited;
import lk.globaltrade.context.AuditContext;
import lk.globaltrade.dto.CarrierResponseDTO;
import lk.globaltrade.entity.Carrier;
import lk.globaltrade.entity.Shipment;
import lk.globaltrade.enums.ShipmentStatus;
import lk.globaltrade.enums.UserStatus;
import lk.globaltrade.exception.ShipmentNotFoundException;
import lk.globaltrade.service.ShipmentService;

import java.util.List;

@Stateless
public class ShipmentServiceBean implements ShipmentService {

    @Inject
    private AuditContext auditContext;

    @PersistenceContext
    private EntityManager em;

    @Override
    public List<CarrierResponseDTO> getAllCarriers() {

        List<Carrier> carriers =
                em.createQuery(
                        "SELECT c FROM Carrier c ORDER BY c.carrierName",
                        Carrier.class
                ).getResultList();

        return carriers.stream()
                .map(c -> new CarrierResponseDTO(
                        c.getCarrierId(),
                        c.getCarrierName()
                ))
                .toList();

    }

    @Override
    @TransactionAttribute(TransactionAttributeType.SUPPORTS)
    public List<Shipment> getAllShipments() {

        return em.createQuery(
                """
                        SELECT s
                        FROM Shipment s
                        JOIN FETCH s.purchaseOrder
                        JOIN FETCH s.warehouse
                        JOIN FETCH s.carrier
                        ORDER BY s.shipmentCode
                        """,
                Shipment.class
        ).getResultList();

    }

    @Override
    @Audited
    @TransactionAttribute(TransactionAttributeType.REQUIRED)
    public void updateShipmentStatus(String shipmentCode, String status) {

        auditContext.setAction("UPDATE_SHIPMENT_STATUS");
        auditContext.setDescription(
                "Updated shipment " + shipmentCode +
                        " status to " + status
        );

        Shipment shipment =
                em.createQuery(
                                "SELECT s FROM Shipment s " +
                                        "WHERE s.shipmentCode = :code",
                                Shipment.class
                        )
                        .setParameter("code", shipmentCode)
                        .getResultStream()
                        .findFirst()
                        .orElse(null);

        if (shipment == null) {

            throw new ShipmentNotFoundException(
                    "Shipment not found: " + shipmentCode
            );
        }

        try {

            ShipmentStatus shipmentStatus =
                    ShipmentStatus.valueOf(status);

            shipment.setStatus(shipmentStatus);

        } catch (IllegalArgumentException e) {

            throw new IllegalArgumentException(
                    "Invalid shipment status: " + status
            );
        }


    }

    @Override
    public String getLogisticMangerEmail() {

        return em.createQuery(
                        """
                                SELECT u.email
                                FROM User u
                                JOIN u.userRoles r
                                WHERE r.role = :role
                                  AND u.userStatus = :status
                                ORDER BY u.id ASC
                                """,
                        String.class
                )
                .setParameter("role", "LOGISTICS_COORDINATOR")
                .setParameter("status", UserStatus.ACTIVE)
                .setMaxResults(1)
                .getResultStream()
                .findFirst()
                .orElse(null);

    }

}

