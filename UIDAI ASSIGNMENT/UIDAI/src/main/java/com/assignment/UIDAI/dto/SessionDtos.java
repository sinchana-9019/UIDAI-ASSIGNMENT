package com.assignment.UIDAI.dto;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public class SessionDtos {
    public record CreateSessionRequest(UUID userId, String deviceId) {}
    public record CreateSessionResponse(UUID sessionId, Instant createdAt) {}

    public record SessionDetails(
            UUID sessionId,
            UUID userId,
            String deviceId,
            Instant createdAt,
            List<CaptureSummary> captures
    ) {}

    public record CaptureSummary(
            UUID captureId,
            String fingerPosition,
            float blurScore,
            String brightnessLevel,
            boolean focusLocked,
            boolean livenessDetected,
            String imageUrl,
            Instant capturedAt
    ) {}
}


