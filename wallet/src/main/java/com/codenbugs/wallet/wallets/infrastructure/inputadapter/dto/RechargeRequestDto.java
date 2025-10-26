package com.codenbugs.wallet.wallets.infrastructure.inputadapter.dto;

import com.codenbugs.wallet.wallets.application.usecase.recharge.RechargeWalletCaseDto;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Builder;

import java.math.BigDecimal;
import java.util.UUID;

@Builder(toBuilder = true)
public record RechargeRequestDto(
        @NotNull
        UUID walletId,
        @PositiveOrZero
        BigDecimal amount
) {

    public RechargeWalletCaseDto toCaseDto() {
        return new RechargeWalletCaseDto(walletId, amount);
    }
}
