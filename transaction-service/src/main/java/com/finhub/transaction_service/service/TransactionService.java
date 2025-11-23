package com.finhub.transaction_service.service;

import com.finhub.transaction_service.entity.Transaction;
import com.finhub.transaction_service.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository transactionRepository;

    @Transactional
    public Transaction createTransaction(Transaction tx){
        return transactionRepository.save(tx);
    }

    public Transaction getTransaction(UUID uuid){
        return transactionRepository.findByUuid(uuid)
                .orElseThrow(() -> new RuntimeException("Transaction không tồn tại"));
    }

    public List<Transaction> getTransactionsByWalletId(Long walletId){
        return transactionRepository.findByWalletId(walletId);
    }
}
