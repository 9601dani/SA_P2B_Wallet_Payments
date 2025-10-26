package com.codenbugs.wallet.transacctions.infrastructure.inputadapter.dto;

import lombok.Builder;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Builder(toBuilder = true)
public record TransactionResponseDto(
        UUID id,
        UUID walletId,
        BigDecimal amount,
        String transactionType,
        String description,
        Instant transactionDate
) {
}
