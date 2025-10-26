package com.codenbugs.wallet.wallets.domain.model;

import com.codenbugs.wallet.common.domain.annotations.DomainEntity;
import com.codenbugs.wallet.transacctions.domain.enums.TransactionTargetType;
import com.codenbugs.wallet.wallets.domain.enums.WalletTargetType;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@DomainEntity
@Getter
public class WalletDomainEntity {
    private UUID id;
    private WalletTargetType ownerType;
    private UUID ownerId;
    @Setter
    private BigDecimal balance;
    private TransactionTargetType typeTransaction;

    public WalletDomainEntity(UUID id, WalletTargetType ownerType, UUID ownerId, BigDecimal balance) {
        this.id = id;
        this.ownerType = ownerType;
        this.ownerId = ownerId;
        this.balance = balance;
    }

    // para crear nuevas wallets y balance en 0
    public WalletDomainEntity(WalletTargetType ownerType, UUID ownerId) {
        this.ownerType = ownerType;
        this.ownerId = ownerId;
        this.balance = BigDecimal.ZERO;
    }

    // para transaccion recarga
    public WalletDomainEntity(UUID id, BigDecimal balance) {
        this.id = id;
        this.balance = balance;
    }

    // para transaccion debito
    public WalletDomainEntity(UUID id, BigDecimal balance, TransactionTargetType typeTransaction) {
        this.id = id;
        this.balance = balance;
        this.typeTransaction = typeTransaction;
    }
}
