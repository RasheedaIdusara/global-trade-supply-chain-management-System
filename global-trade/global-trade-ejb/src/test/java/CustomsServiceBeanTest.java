import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import lk.globaltrade.context.AuditContext;
import lk.globaltrade.entity.Customs;
import lk.globaltrade.entity.Shipment;
import lk.globaltrade.enums.ShipmentStatus;
import lk.globaltrade.servicebeans.CustomsServiceBean;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CustomsServiceBeanTest {

    @Mock
    private EntityManager em;

    @Mock
    private AuditContext auditContext;

    @Mock
    private Shipment shipment;

    @Mock
    private TypedQuery<Long> query;

    @InjectMocks
    private CustomsServiceBean customsService;

    @Test
    void shouldAddShipmentToCustomsSuccessfully() {

        when(em.find(
                Shipment.class,
                "SH001"
        )).thenReturn(shipment);

        when(shipment.getStatus())
                .thenReturn(ShipmentStatus.CUSTOMS);

        when(em.createQuery(
                """
                SELECT COUNT(c)
                FROM Customs c
                WHERE c.shipment = :shipment
                """,
                Long.class
        )).thenReturn(query);

        when(query.setParameter(
                "shipment",
                shipment
        )).thenReturn(query);

        when(query.getSingleResult())
                .thenReturn(0L);

        customsService.addToCustoms("SH001");

        verify(em, times(1))
                .persist(any(Customs.class));

        verify(auditContext, times(1))
                .setAction("ADD_SHIPMENT_TO_CUSTOMS");

        verify(auditContext, times(1))
                .setDescription(
                        "Added shipment SH001 to customs processing."
                );
    }

}
