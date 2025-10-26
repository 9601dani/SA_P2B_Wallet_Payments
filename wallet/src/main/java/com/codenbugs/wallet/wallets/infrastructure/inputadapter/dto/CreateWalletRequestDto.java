package com.codenbugs.wallet.wallets.infrastructure.inputadapter.dto;

import com.codenbugs.wallet.wallets.application.usecase.created.CreateWalletCaseDto;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.util.UUID;

@Builder(toBuilder = true)
public record CreateWalletRequestDto(
        @NotNull
        String ownerType,
        @NotNull
        UUID ownerId) {

    public CreateWalletCaseDto toCaseDto() {
        return  new CreateWalletCaseDto(ownerType, ownerId);
    }

}