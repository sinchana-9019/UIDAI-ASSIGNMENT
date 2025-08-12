package com.assignment.UIDAI.service;

import com.assignment.UIDAI.model.AuditLog;
import com.assignment.UIDAI.repository.AuditLogRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class AuditService {

    private final AuditLogRepository auditLogRepository;

    public AuditService(AuditLogRepository auditLogRepository) {
        this.auditLogRepository = auditLogRepository;
    }

    public void record(AuditLog.EventType eventType, String details) {
        var log = new AuditLog();
        log.setEventType(eventType);
        log.setDetails(details);
        log.setTimestamp(Instant.now());
        auditLogRepository.save(log);
    }
}


