package dev.jonkursani.hello.repository;

import dev.jonkursani.hello.domain.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AppUserRepository extends JpaRepository<AppUser, Long> {
    // findAll()
    // findById()
    // save()
    Optional<AppUser> findByUsername(String username);
    boolean existsByUsername(String username);
}
