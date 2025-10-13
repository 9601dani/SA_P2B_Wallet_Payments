package com.codenbugs.wallet.globalCost.infrastructure.inputadapter.dto;

import lombok.Builder;

import java.math.BigDecimal;
import java.util.UUID;

@Builder(toBuilder = true)
public record GlobalCostCinemaResponseDto(
        UUID id,
        BigDecimal cost
) {
}
