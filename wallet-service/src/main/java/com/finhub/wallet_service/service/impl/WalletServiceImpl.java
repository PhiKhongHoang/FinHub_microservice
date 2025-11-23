package com.finhub.wallet_service.service.impl;

import com.finhub.wallet_service.dto.response.WalletResponse;
import com.finhub.wallet_service.entity.Wallet;
import com.finhub.wallet_service.event.UserCreatedEvent;
import com.finhub.wallet_service.repository.WalletRepository;
import com.finhub.wallet_service.service.WalletService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class WalletServiceImpl implements WalletService {


    private final WalletRepository walletRepository;

    // Nạp tiền
    @Override
    @Transactional(rollbackFor = Exception.class)
    public WalletResponse deposit(String userId, BigDecimal amount) {

        if (amount.compareTo(BigDecimal.ZERO) <= 0)
            throw new RuntimeException("Deposit amount must be positive");

        Wallet wallet = walletRepository.findByUserIdForUpdate(userId)
                .orElseThrow(() -> new RuntimeException("Wallet not found"));

        wallet.setBalance(wallet.getBalance().add(amount));
        walletRepository.save(wallet);

        return new WalletResponse(wallet.getUuid(), wallet.getUserId(),
                wallet.getBalance(), wallet.getCurrency());
    }

    // Chuyển tiền
    @Override
    @Transactional(rollbackFor = Exception.class)
    public WalletResponse transfer(String fromUserId, String toUserId, BigDecimal amount) {

        if (amount.compareTo(BigDecimal.ZERO) <= 0)
            throw new RuntimeException("Transfer amount must be positive");

        if (fromUserId.equals(toUserId))
            throw new RuntimeException("Cannot transfer to the same wallet");

        Wallet from = walletRepository.findByUserIdForUpdate(fromUserId)
                .orElseThrow(() -> new RuntimeException("Sender wallet not found"));

        Wallet to = walletRepository.findByUserIdForUpdate(toUserId)
                .orElseThrow(() -> new RuntimeException("Receiver wallet not found"));

        if (from.getBalance().compareTo(amount) < 0)
            throw new RuntimeException("Insufficient balance");

        from.setBalance(from.getBalance().subtract(amount));
        to.setBalance(to.getBalance().add(amount));

        // save both
        walletRepository.save(from);
        walletRepository.save(to);

        return new WalletResponse(from.getUuid(), from.getUserId(),
                from.getBalance(), from.getCurrency());
    }

    @Override
    @Transactional(readOnly = true)
    public WalletResponse getByUuid(String uuid) {
        Wallet wallet = walletRepository.findByUuid(uuid)
                .orElseThrow(() -> new RuntimeException("Wallet not found"));

        return new WalletResponse(wallet.getUuid(), wallet.getUserId(),
                wallet.getBalance(), wallet.getCurrency());
    }

    @Override
    @Transactional(readOnly = true)
    public WalletResponse getByUserId(String userId) {
        Wallet wallet = walletRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Wallet not found"));

        return new WalletResponse(wallet.getUuid(), wallet.getUserId(),
                wallet.getBalance(), wallet.getCurrency());
    }

    @Override
    @Transactional
    public WalletResponse create(UserCreatedEvent ev) {

        // nếu ví đã tồn tại → trả thẳng response
        Wallet existing = walletRepository.findByUserId(ev.getUserId())
                .orElse(null);

        Wallet w = (existing != null)
                ? existing
                : walletRepository.save(
                Wallet.builder()
                        .userId(ev.getUserId())
                        .balance(BigDecimal.ZERO)
                        .currency("VND")
                        .build()
        );

        // convert entity → dto (inline)
        return new WalletResponse(
                w.getUuid(),
                w.getUserId(),
                w.getBalance(),
                w.getCurrency()
        );
    }

    @Override
    @Transactional
    public void deleteByUserId(String userId){
        if(walletRepository.existsByUserId(userId)) walletRepository.deleteByUserId(userId);
    }
}
