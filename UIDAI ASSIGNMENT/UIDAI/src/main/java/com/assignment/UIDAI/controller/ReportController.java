package com.assignment.UIDAI.controller;

import com.assignment.UIDAI.dto.ReportDtos;
import com.assignment.UIDAI.model.AuditLog;
import com.assignment.UIDAI.service.AuditService;
import com.assignment.UIDAI.service.ReportService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/reports")
public class ReportController {
    private final ReportService reportService;
    private final AuditService auditService;

    public ReportController(ReportService reportService, AuditService auditService) {
        this.reportService = reportService;
        this.auditService = auditService;
    }

    @GetMapping("/session/{sessionId}")
    public ResponseEntity<ReportDtos.SessionReport> getSessionReport(@PathVariable UUID sessionId) {
        var report = reportService.getSessionReport(sessionId);
        auditService.record(AuditLog.EventType.FETCH, "reportSessionId=" + sessionId);
        return ResponseEntity.ok(report);
    }
}


