package com.finhub.transaction_service.repository;

import com.finhub.transaction_service.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    Optional<Transaction> findByUuid(UUID uuid);
    List<Transaction> findByWalletId(Long walletId);
}
