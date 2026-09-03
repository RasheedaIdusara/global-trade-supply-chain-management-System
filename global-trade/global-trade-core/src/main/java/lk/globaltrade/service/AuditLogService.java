package lk.globaltrade.service;

import lk.globaltrade.dto.AuditLogResponseDTO;
import lk.globaltrade.entity.AuditLog;

import java.util.List;

public interface AuditLogService {

    void save(AuditLog auditLog);

    List<AuditLogResponseDTO> getRecentLogs(int limit);

    List<AuditLogResponseDTO> getAllLogs();

}
