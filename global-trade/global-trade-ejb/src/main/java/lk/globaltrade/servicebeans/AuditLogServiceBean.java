package lk.globaltrade.servicebeans;

import jakarta.ejb.Stateless;
import jakarta.ejb.TransactionAttribute;
import jakarta.ejb.TransactionAttributeType;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lk.globaltrade.dto.AuditLogResponseDTO;
import lk.globaltrade.entity.AuditLog;
import lk.globaltrade.service.AuditLogService;

import java.util.List;

@Stateless
public class AuditLogServiceBean implements AuditLogService {

    @PersistenceContext
    private EntityManager em;

    @Override
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public void save(AuditLog auditLog) {
        em.persist(auditLog);
    }

    @Override
    @TransactionAttribute(
            TransactionAttributeType.SUPPORTS
    )
    public List<AuditLogResponseDTO> getRecentLogs(int limit) {

        int safeLimit = Math.max(
                1,
                Math.min(limit, 20)
        );

        return em.createQuery(
                        """
                        SELECT a
                        FROM AuditLog a
                        ORDER BY a.timestamp DESC
                        """,
                        AuditLog.class
                )
                .setMaxResults(safeLimit)
                .getResultList()
                .stream()
                .map(this::toDTO)
                .toList();

    }

    @Override
    @TransactionAttribute(
            TransactionAttributeType.SUPPORTS
    )
    public List<AuditLogResponseDTO> getAllLogs() {

        return em.createQuery(
                        """
                        SELECT a
                        FROM AuditLog a
                        ORDER BY a.timestamp DESC
                        """,
                        AuditLog.class
                )
                .getResultList()
                .stream()
                .map(this::toDTO)
                .toList();

    }

    private AuditLogResponseDTO toDTO(
            AuditLog auditLog
    ) {

        return new AuditLogResponseDTO(
                auditLog.getId(),
                auditLog.getEmail(),
                auditLog.getRole(),
                auditLog.getAction(),
                auditLog.getDescription(),
                auditLog.getStatus() != null
                        ? auditLog.getStatus().name()
                        : null,
                auditLog.getTimestamp() != null
                        ? auditLog.getTimestamp().toString()
                        : null
        );
    }

}
