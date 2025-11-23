package com.finhub.wallet_service.event;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class WalletCreationFailedEvent {
    private String userId;
    private String reason;
}
