package org.pm.authservice.repository;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import org.pm.authservice.modal.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {
  Optional<User> getUserByEmail(String email);
}
