package com.codenbugs.wallet.wallets.application.usecase.recharge;

import com.codenbugs.wallet.wallets.domain.model.WalletDomainEntity;
import lombok.AllArgsConstructor;
import lombok.Value;

import java.math.BigDecimal;
import java.util.UUID;

@Value
@AllArgsConstructor
public class RechargeWalletCaseDto {
    UUID walletId;
    BigDecimal amount;

    public WalletDomainEntity toDomainEntity() {
        return new WalletDomainEntity(walletId, amount);
    }
}
