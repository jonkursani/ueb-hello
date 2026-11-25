package dev.jonkursani.hello.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AppUser {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 1. dy përdorues me të njëjtin emër: databaza s'e lejon
    @Column(nullable = false, unique = true)
    private String username;

    // 2. hash-i, kurrë fjalëkalimi
    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String role;
}