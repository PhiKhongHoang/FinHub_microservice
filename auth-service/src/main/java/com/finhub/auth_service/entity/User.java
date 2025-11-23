package com.finhub.auth_service.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.Instant;
import java.util.Set;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Entity(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    String id;

    @Column(name = "username", unique = true)
    String username;
    String password;

    @Column(name = "email", unique = true)
    String email;

    @Column(name = "email_verified", nullable = false)
    boolean emailVerified;

    @ManyToMany
    Set<Role> roles;

    @PrePersist
    void onCreate() {
        emailVerified = false;
    }
}
