package com.codenbugs.wallet.wallets.infrastructure.inputadapter.dto;

import com.codenbugs.wallet.wallets.application.usecase.debit.DebitWalletCaseDto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Builder;

import java.math.BigDecimal;
import java.util.UUID;

@Builder(toBuilder = true)
public record DebitRequestDto(
        @NotNull
        UUID walletId,
        @PositiveOrZero
        BigDecimal amount,
        @NotBlank
        String typeTransaction
) {

    public DebitWalletCaseDto toCaseDto() {
        return new DebitWalletCaseDto(walletId, amount, typeTransaction);
    }

}
