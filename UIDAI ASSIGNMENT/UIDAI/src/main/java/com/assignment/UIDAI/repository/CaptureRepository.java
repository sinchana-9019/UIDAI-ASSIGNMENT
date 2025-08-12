package com.assignment.UIDAI.repository;

import com.assignment.UIDAI.model.Capture;
import com.assignment.UIDAI.model.Session;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface CaptureRepository extends JpaRepository<Capture, UUID> {
    List<Capture> findBySession(Session session);
    List<Capture> findBySession_SessionId(UUID sessionId);
    List<Capture> findBySession_User_UserId(UUID userId);
}


