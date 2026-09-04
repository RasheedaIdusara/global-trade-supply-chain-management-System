import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import lk.globaltrade.context.AuditContext;
import lk.globaltrade.entity.Shipment;
import lk.globaltrade.enums.ShipmentStatus;
import lk.globaltrade.exception.ShipmentNotFoundException;
import lk.globaltrade.servicebeans.ShipmentServiceBean;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ShipmentServiceBeanTest {

    @Mock
    private EntityManager em;

    @Mock
    private AuditContext auditContext;

    @Mock
    private TypedQuery<Shipment> query;

    @Mock
    private Shipment shipment;

    @InjectMocks
    private ShipmentServiceBean shipmentService;

    @Test
    void shouldUpdateShipmentStatusSuccessfully() {

        when(em.createQuery(
                "SELECT s FROM Shipment s WHERE s.shipmentCode = :code",
                Shipment.class
        )).thenReturn(query);

        when(query.setParameter("code", "SH001"))
                .thenReturn(query);

        when(query.getResultStream())
                .thenReturn(Stream.of(shipment));

        shipmentService.updateShipmentStatus(
                "SH001",
                "DELIVERED"
        );

        verify(shipment).setStatus(
                lk.globaltrade.enums.ShipmentStatus.DELIVERED
        );

        verify(auditContext).setAction(
                "UPDATE_SHIPMENT_STATUS"
        );

        verify(em).createQuery(
                "SELECT s FROM Shipment s WHERE s.shipmentCode = :code",
                Shipment.class
        );
    }

    @Test
    void shouldThrowExceptionWhenShipmentNotFound() {

        when(em.createQuery(
                "SELECT s FROM Shipment s WHERE s.shipmentCode = :code",
                Shipment.class
        )).thenReturn(query);

        when(query.setParameter("code", "SH999"))
                .thenReturn(query);

        when(query.getResultStream())
                .thenReturn(Stream.empty());

        assertThrows(
                ShipmentNotFoundException.class,
                () -> shipmentService.updateShipmentStatus(
                        "SH999",
                        "DELIVERED"
                )
        );
    }

    @Test
    void shouldThrowExceptionWhenShipmentStatusIsInvalid() {

        when(em.createQuery(
                "SELECT s FROM Shipment s WHERE s.shipmentCode = :code",
                Shipment.class
        )).thenReturn(query);

        when(query.setParameter("code", "SH001"))
                .thenReturn(query);

        when(query.getResultStream())
                .thenReturn(Stream.of(shipment));

        assertThrows(
                IllegalArgumentException.class,
                () -> shipmentService.updateShipmentStatus(
                        "SH001",
                        "INVALID_STATUS"
                )
        );

        verify(shipment, never()).setStatus(any(ShipmentStatus.class));
    }

}
