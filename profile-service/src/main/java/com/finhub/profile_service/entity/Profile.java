package com.finhub.profile_service.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Entity(name = "profiles")
public class Profile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false, unique=true)
    String uuid;

    @Column(nullable=false, unique=true)
    String userId;

    String fullName;

    String phoneNumber;

    Boolean active;

    Instant createdAt;
    Instant updatedAt;

    @PrePersist
    void onCreate() {
        createdAt = Instant.now();
        active = false;
        uuid = UUID.randomUUID().toString();
    }

    @PreUpdate
    void onUpdate() {
        updatedAt = Instant.now();
    }

}
