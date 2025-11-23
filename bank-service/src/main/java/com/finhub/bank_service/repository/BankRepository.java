package com.finhub.bank_service.repository;

import com.finhub.bank_service.entity.Bank;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.UUID;

public interface BankRepository extends JpaRepository<Bank, Long> {
    Optional<Bank> findByUuid(UUID uuid);
    void deleteByUuid(UUID uuid);
}
