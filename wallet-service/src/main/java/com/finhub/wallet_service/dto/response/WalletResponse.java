package com.finhub.wallet_service.dto.response;

import java.math.BigDecimal;

public record WalletResponse(String uuid, String userId, BigDecimal balance, String
currency) {}