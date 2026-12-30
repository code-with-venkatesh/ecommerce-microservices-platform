package org.example.user_auth_service.repos;

import org.example.user_auth_service.models.UserSession;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SessionRepo extends JpaRepository<UserSession,Long> {
    Optional<UserSession> findByToken(String token);
}
