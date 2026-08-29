package lk.globaltrade.servicebeans;

import jakarta.ejb.Stateless;
import jakarta.ejb.TransactionAttribute;
import jakarta.ejb.TransactionAttributeType;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lk.globaltrade.entity.AuditLog;
import lk.globaltrade.service.AuditLogService;

@Stateless
public class AuditLogServiceBean implements AuditLogService {

    @PersistenceContext
    private EntityManager em;

    @Override
    public void save(AuditLog auditLog) {
        em.persist(auditLog);
    }
}
