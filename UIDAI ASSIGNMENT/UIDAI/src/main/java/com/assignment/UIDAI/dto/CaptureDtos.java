package com.assignment.UIDAI.dto;

import java.time.Instant;
import java.util.UUID;

public class CaptureDtos {
    public record CreateCaptureRequest(
            UUID sessionId,
            String fingerPosition,
            float blurScore,
            String brightnessLevel,
            boolean focusLocked,
            boolean livenessDetected,
            String imageUrl,
            Instant capturedAt
    ) {}

    public record CaptureResponse(
            UUID captureId,
            UUID sessionId,
            String fingerPosition,
            float blurScore,
            String brightnessLevel,
            boolean focusLocked,
            boolean livenessDetected,
            String imageUrl,
            Instant capturedAt
    ) {}
}


