package com.assignment.UIDAI.service;

import com.assignment.UIDAI.dto.SessionDtos;
import com.assignment.UIDAI.model.Session;
import com.assignment.UIDAI.model.User;
import com.assignment.UIDAI.model.AuditLog;
import com.assignment.UIDAI.repository.SessionRepository;
import com.assignment.UIDAI.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

@Service
public class SessionService {

    private final SessionRepository sessionRepository;
    private final UserRepository userRepository;
    private final AuditService auditService;

    public SessionService(SessionRepository sessionRepository, UserRepository userRepository, AuditService auditService) {
        this.sessionRepository = sessionRepository;
        this.userRepository = userRepository;
        this.auditService = auditService;
    }

    @Transactional
    public SessionDtos.CreateSessionResponse createSession(SessionDtos.CreateSessionRequest request) {
        User user = userRepository.findById(request.userId())
                .orElseGet(() -> {
                    User u = new User();
                    u.setUserId(request.userId());
                    u.setName("User-" + request.userId());
                    u.setEmail(request.userId() + "@example.com");
                    return userRepository.save(u);
                });

        Session session = new Session();
        session.setSessionId(UUID.randomUUID());
        session.setUser(user);
        session.setDeviceId(request.deviceId());
        session.setCreatedAt(Instant.now());

        Session saved = sessionRepository.save(session);
        auditService.record(AuditLog.EventType.CREATE_SESSION, "sessionId=" + saved.getSessionId() + ", userId=" + user.getUserId());
        return new SessionDtos.CreateSessionResponse(saved.getSessionId(), saved.getCreatedAt());
    }

    public Optional<Session> getSession(UUID sessionId) {
        return sessionRepository.findById(sessionId);
    }
}


