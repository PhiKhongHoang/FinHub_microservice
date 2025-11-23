package com.finhub.wallet_service.controller;

import com.finhub.wallet_service.dto.response.WalletResponse;
import com.finhub.wallet_service.dto.request.DepositRequest;
import com.finhub.wallet_service.dto.request.TransferRequest;
import com.finhub.wallet_service.service.WalletService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/wallets")
@RequiredArgsConstructor
public class WalletController {

    private final WalletService walletService;

    // Nạp tiền vào ví
    @PostMapping("/deposit")
    public WalletResponse deposit(@RequestBody DepositRequest request) {
        String userId = SecurityContextHolder.getContext().getAuthentication().getName();
        return walletService.deposit(userId, request.amount());
    }

    // Chuyển tiền giữa các ví
    @PostMapping("/transfer")
    public WalletResponse transfer(@RequestBody TransferRequest request) {
        String fromUserId = SecurityContextHolder.getContext().getAuthentication().getName();
        return walletService.transfer(fromUserId, request.toUserId(), request.amount());
    }

    // Lấy thông tin ví theo UUID
    @GetMapping("/{uuid}")
    public WalletResponse getByUuid(@PathVariable String uuid) {
        return walletService.getByUuid(uuid);
    }

    // Lấy ví của user theo userId (internal)
    @GetMapping("/user/{userId}")
    public WalletResponse getByUserId(@PathVariable String userId) {
        return walletService.getByUserId(userId);
    }
}
