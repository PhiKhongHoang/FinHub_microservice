package com.finhub.transaction_service.controller;

import com.finhub.transaction_service.entity.Transaction;
import com.finhub.transaction_service.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    // Tạo transaction
    @PostMapping
    public ResponseEntity<Transaction> createTransaction(@RequestBody Transaction tx){
        return ResponseEntity.ok(transactionService.createTransaction(tx));
    }

    // Lấy tất cả transaction của wallet
    @GetMapping("/wallet/{walletId}")
    public ResponseEntity<List<Transaction>> getTransactionsByWallet(@PathVariable Long walletId){
        return ResponseEntity.ok(transactionService.getTransactionsByWalletId(walletId));
    }

    // Lấy chi tiết transaction theo UUID
    @GetMapping("/{uuid}")
    public ResponseEntity<Transaction> getTransaction(@PathVariable UUID uuid){
        return ResponseEntity.ok(transactionService.getTransaction(uuid));
    }
}
