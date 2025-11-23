package com.finhub.wallet_service.dto.request;

import java.math.BigDecimal;

public record TransferRequest(
        String toUserId,
        BigDecimal amount
) {}
