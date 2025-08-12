package com.assignment.UIDAI.model;

import com.assignment.UIDAI.enums.FingerPosition;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "captures")
public class Capture {

    @Id
    private UUID captureId;

    @ManyToOne(optional = false)
    @JoinColumn(name = "session_id", nullable = false)
    private Session session;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private FingerPosition fingerPosition;

    @Column(nullable = false)
    private float blurScore;

    @Column(nullable = false)
    private String brightnessLevel; // e.g., BRIGHT, DARK, PERFECT

    @NotNull
    @Column(nullable = false)
    private Boolean focusLocked;

    @NotNull
    @Column(nullable = false)
    private Boolean livenessDetected;

    @Column(nullable = false)
    private String imageUrl;

    @Column(nullable = false)
    private Instant capturedAt;

    public UUID getCaptureId() {
        return captureId;
    }

    public void setCaptureId(UUID captureId) {
        this.captureId = captureId;
    }

    public Session getSession() {
        return session;
    }

    public void setSession(Session session) {
        this.session = session;
    }

    public FingerPosition getFingerPosition() {
        return fingerPosition;
    }

    public void setFingerPosition(FingerPosition fingerPosition) {
        this.fingerPosition = fingerPosition;
    }

    public float getBlurScore() {
        return blurScore;
    }

    public void setBlurScore(float blurScore) {
        this.blurScore = blurScore;
    }

    public String getBrightnessLevel() {
        return brightnessLevel;
    }

    public void setBrightnessLevel(String brightnessLevel) {
        this.brightnessLevel = brightnessLevel;
    }

    public Boolean getFocusLocked() {
        return focusLocked;
    }

    public void setFocusLocked(Boolean focusLocked) {
        this.focusLocked = focusLocked;
    }

    public Boolean getLivenessDetected() {
        return livenessDetected;
    }

    public void setLivenessDetected(Boolean livenessDetected) {
        this.livenessDetected = livenessDetected;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public Instant getCapturedAt() {
        return capturedAt;
    }

    public void setCapturedAt(Instant capturedAt) {
        this.capturedAt = capturedAt;
    }
}


