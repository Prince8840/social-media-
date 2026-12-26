package com.connectsphere.service;

import com.connectsphere.entity.AuditLog;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface AuditLogService {
    void logAction(String username, String action, String details, String ipAddress);
    Page<AuditLog> getAuditLogs(Pageable pageable);
}
