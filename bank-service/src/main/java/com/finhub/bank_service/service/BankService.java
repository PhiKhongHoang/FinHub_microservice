package com.finhub.bank_service.service;

import com.finhub.bank_service.entity.Bank;
import com.finhub.bank_service.repository.BankRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class BankService {

    private final BankRepository bankRepository;

    public Bank getBankByUuid(UUID uuid) {
        return bankRepository.findByUuid(uuid)
                .orElseThrow(() -> new RuntimeException("Bank không tồn tại"));
    }

    @Transactional
    public void deleteBank(UUID uuid) {
        if (!bankRepository.findByUuid(uuid).isPresent()) {
            throw new RuntimeException("Bank không tồn tại");
        }
        bankRepository.deleteByUuid(uuid);
    }
}
