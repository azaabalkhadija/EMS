package com.ems.emsbackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ems.emsbackend.model.User;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}
