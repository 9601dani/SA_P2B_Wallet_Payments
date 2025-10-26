package com.codenbugs.wallet.wallets.infrastructure.inputadapter.dto;

import lombok.Builder;

import java.math.BigDecimal;
import java.util.UUID;

@Builder(toBuilder = true)
public record WalletResponseDto(
    UUID id,
    String ownerType,
    UUID ownerId,
    BigDecimal balance
) {
}
