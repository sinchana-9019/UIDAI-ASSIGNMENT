package com.assignment.UIDAI.repository;

import com.assignment.UIDAI.model.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface AuditLogRepository extends JpaRepository<AuditLog, UUID> { }


