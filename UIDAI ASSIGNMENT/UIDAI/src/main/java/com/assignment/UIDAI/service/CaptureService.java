package com.assignment.UIDAI.service;

import com.assignment.UIDAI.dto.CaptureDtos;
import com.assignment.UIDAI.enums.FingerPosition;
import com.assignment.UIDAI.model.AuditLog;
import com.assignment.UIDAI.model.Capture;
import com.assignment.UIDAI.model.Session;
import com.assignment.UIDAI.repository.CaptureRepository;
import com.assignment.UIDAI.repository.SessionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class CaptureService {

    private final CaptureRepository captureRepository;
    private final SessionRepository sessionRepository;
    private final AuditService auditService;

    public CaptureService(CaptureRepository captureRepository, SessionRepository sessionRepository, AuditService auditService) {
        this.captureRepository = captureRepository;
        this.sessionRepository = sessionRepository;
        this.auditService = auditService;
    }

    @Transactional
    public CaptureDtos.CaptureResponse create(CaptureDtos.CreateCaptureRequest request) {
        Session session = sessionRepository.findById(request.sessionId())
                .orElseThrow(() -> new IllegalArgumentException("Session not found"));

        Capture capture = new Capture();
        capture.setCaptureId(UUID.randomUUID());
        capture.setSession(session);
        capture.setFingerPosition(FingerPosition.valueOf(request.fingerPosition()));
        capture.setBlurScore(request.blurScore());
        capture.setBrightnessLevel(request.brightnessLevel());
        capture.setFocusLocked(request.focusLocked());
        capture.setLivenessDetected(request.livenessDetected());
        capture.setImageUrl(request.imageUrl());
        capture.setCapturedAt(request.capturedAt());

        Capture saved = captureRepository.save(capture);
        auditService.record(AuditLog.EventType.CAPTURE_ADDED, "captureId=" + saved.getCaptureId() + ", sessionId=" + session.getSessionId());
        return map(saved);
    }

    public CaptureDtos.CaptureResponse get(UUID captureId) {
        return captureRepository.findById(captureId).map(this::map)
                .orElseThrow(() -> new IllegalArgumentException("Capture not found"));
    }

    public List<CaptureDtos.CaptureResponse> listBySession(UUID sessionId) {
        return captureRepository.findBySession_SessionId(sessionId).stream().map(this::map).collect(Collectors.toList());
    }

    public List<CaptureDtos.CaptureResponse> listByUser(UUID userId) {
        return captureRepository.findBySession_User_UserId(userId).stream().map(this::map).collect(Collectors.toList());
    }

    private CaptureDtos.CaptureResponse map(Capture capture) {
        return new CaptureDtos.CaptureResponse(
                capture.getCaptureId(),
                capture.getSession().getSessionId(),
                capture.getFingerPosition().name(),
                capture.getBlurScore(),
                capture.getBrightnessLevel(),
                capture.getFocusLocked(),
                capture.getLivenessDetected(),
                capture.getImageUrl(),
                capture.getCapturedAt()
        );
    }
}


