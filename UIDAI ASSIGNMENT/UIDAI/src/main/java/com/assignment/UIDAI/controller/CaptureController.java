package com.assignment.UIDAI.controller;

import com.assignment.UIDAI.dto.CaptureDtos;
import com.assignment.UIDAI.model.AuditLog;
import com.assignment.UIDAI.service.AuditService;
import com.assignment.UIDAI.service.CaptureService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/captures")
public class CaptureController {
    private final CaptureService captureService;
    private final AuditService auditService;

    public CaptureController(CaptureService captureService, AuditService auditService) {
        this.captureService = captureService;
        this.auditService = auditService;
    }

    @PostMapping
    public ResponseEntity<CaptureDtos.CaptureResponse> create(@Valid @RequestBody CaptureDtos.CreateCaptureRequest request) {
        var response = captureService.create(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{captureId}")
    public ResponseEntity<CaptureDtos.CaptureResponse> get(@PathVariable UUID captureId) {
        var resp = captureService.get(captureId);
        auditService.record(AuditLog.EventType.FETCH, "captureId=" + captureId);
        return ResponseEntity.ok(resp);
    }

    @GetMapping("/session/{sessionId}")
    public ResponseEntity<List<CaptureDtos.CaptureResponse>> bySession(@PathVariable UUID sessionId) {
        var list = captureService.listBySession(sessionId);
        auditService.record(AuditLog.EventType.FETCH, "capturesBySession=" + sessionId);
        return ResponseEntity.ok(list);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<CaptureDtos.CaptureResponse>> byUser(@PathVariable UUID userId) {
        var list = captureService.listByUser(userId);
        auditService.record(AuditLog.EventType.FETCH, "capturesByUser=" + userId);
        return ResponseEntity.ok(list);
    }
}


