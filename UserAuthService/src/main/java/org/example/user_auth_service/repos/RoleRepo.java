package org.example.user_auth_service.repos;

import org.example.user_auth_service.models.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepo extends JpaRepository<Role,Long> {
    Optional<Role> findByValue(String value);
}
