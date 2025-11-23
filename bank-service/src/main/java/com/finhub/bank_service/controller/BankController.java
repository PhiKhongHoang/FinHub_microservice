package com.finhub.bank_service.controller;

import com.finhub.bank_service.entity.Bank;
import com.finhub.bank_service.service.BankService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/banks")
@RequiredArgsConstructor
public class BankController {

    private final BankService bankService;

    // Lấy chi tiết bank theo UUID
    @GetMapping("/{uuid}")
    public ResponseEntity<Bank> getBank(@PathVariable UUID uuid){
        return ResponseEntity.ok(bankService.getBankByUuid(uuid));
    }

    // Xóa bank theo UUID
    @DeleteMapping("/{uuid}")
    public ResponseEntity<String> deleteBank(@PathVariable UUID uuid){
        bankService.deleteBank(uuid);
        return ResponseEntity.ok("Bank đã được xóa thành công");
    }
}
