package com.finhub.wallet_service.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Wallet {
    @Id
    @GeneratedValue
    private Long id;

    @Column(nullable=false, unique=true)
    String uuid;

    private String userId;
    private BigDecimal balance;
    private String currency = "VND";

    @PrePersist
    void onCreate() {
        uuid = UUID.randomUUID().toString();
        balance = BigDecimal.ZERO;
    }
}
