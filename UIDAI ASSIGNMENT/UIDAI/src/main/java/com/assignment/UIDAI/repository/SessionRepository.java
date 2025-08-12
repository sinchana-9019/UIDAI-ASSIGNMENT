package com.assignment.UIDAI.repository;

import com.assignment.UIDAI.model.Session;
import com.assignment.UIDAI.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface SessionRepository extends JpaRepository<Session, UUID> {
    List<Session> findByUser(User user);
}


