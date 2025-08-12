package com.assignment.UIDAI.service;

import com.assignment.UIDAI.dto.ReportDtos;
import com.assignment.UIDAI.model.Capture;
import com.assignment.UIDAI.repository.CaptureRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ReportService {
    private final CaptureRepository captureRepository;

    public ReportService(CaptureRepository captureRepository) {
        this.captureRepository = captureRepository;
    }

    public ReportDtos.SessionReport getSessionReport(UUID sessionId) {
        List<Capture> captures = captureRepository.findBySession_SessionId(sessionId);
        int total = captures.size();
        double avgBlur = total == 0 ? 0 : captures.stream().mapToDouble(Capture::getBlurScore).average().orElse(0);
        int bright = (int) captures.stream().filter(c -> "BRIGHT".equalsIgnoreCase(c.getBrightnessLevel())).count();
        int dark = (int) captures.stream().filter(c -> "DARK".equalsIgnoreCase(c.getBrightnessLevel())).count();
        int perfect = (int) captures.stream().filter(c -> "PERFECT".equalsIgnoreCase(c.getBrightnessLevel())).count();
        int passRate = total == 0 ? 0 : (int) Math.round(100.0 * captures.stream().filter(Capture::getLivenessDetected).count() / total);
        return new ReportDtos.SessionReport(total, avgBlur, bright, dark, perfect, passRate);
    }
}


