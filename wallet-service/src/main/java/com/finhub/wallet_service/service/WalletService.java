package com.finhub.wallet_service.service;

import com.finhub.wallet_service.dto.response.WalletResponse;
import com.finhub.wallet_service.entity.Wallet;
import com.finhub.wallet_service.event.UserCreatedEvent;

import java.math.BigDecimal;


public interface WalletService {

    WalletResponse deposit(String userId, BigDecimal amount);

    WalletResponse transfer(String fromUserId, String toUserId, BigDecimal amount);

    WalletResponse getByUuid(String uuid);

    WalletResponse getByUserId(String userId);

    WalletResponse create(UserCreatedEvent ev);

    void deleteByUserId(String userId);
}
