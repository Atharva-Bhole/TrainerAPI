package com.projects.authservice.userservice.Repository;

import com.projects.authservice.userservice.Model.User;
import com.projects.authservice.userservice.Utils.Roles;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {
    Optional<User> findByEmail(String email);
    List<User> findUserByRole(Roles role);
    boolean existsByEmail(String email);
}
