package com.assignment.UIDAI.controller;

import com.assignment.UIDAI.dto.SessionDtos;
import com.assignment.UIDAI.model.Session;
import com.assignment.UIDAI.model.AuditLog;
import com.assignment.UIDAI.service.AuditService;
import com.assignment.UIDAI.service.SessionService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/sessions")
public class SessionController {
    private final SessionService sessionService;
    private final AuditService auditService;

    public SessionController(SessionService sessionService, AuditService auditService) {
        this.sessionService = sessionService;
        this.auditService = auditService;
    }

    @PostMapping
    public ResponseEntity<SessionDtos.CreateSessionResponse> create(@Valid @RequestBody SessionDtos.CreateSessionRequest request) {
        var response = sessionService.createSession(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{sessionId}")
    public ResponseEntity<SessionDtos.SessionDetails> get(@PathVariable UUID sessionId) {
        Session session = sessionService.getSession(sessionId).orElseThrow(() -> new IllegalArgumentException("Session not found"));
        auditService.record(AuditLog.EventType.FETCH, "sessionId=" + sessionId);
        var details = new SessionDtos.SessionDetails(
                session.getSessionId(),
                session.getUser().getUserId(),
                session.getDeviceId(),
                session.getCreatedAt(),
                session.getCaptures().stream().map(c -> new SessionDtos.CaptureSummary(
                        c.getCaptureId(),
                        c.getFingerPosition().name(),
                        c.getBlurScore(),
                        c.getBrightnessLevel(),
                        c.getFocusLocked(),
                        c.getLivenessDetected(),
                        c.getImageUrl(),
                        c.getCapturedAt()
                )).collect(Collectors.toList())
        );
        return ResponseEntity.ok(details);
    }
}


