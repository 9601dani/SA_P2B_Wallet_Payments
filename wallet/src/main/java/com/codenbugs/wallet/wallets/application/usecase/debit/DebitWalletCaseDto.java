package com.codenbugs.wallet.wallets.application.usecase.debit;

import com.codenbugs.wallet.common.application.exception.InvalidPropertyEntityDomain;
import com.codenbugs.wallet.transacctions.domain.enums.TransactionTargetType;
import com.codenbugs.wallet.wallets.domain.enums.WalletTargetType;
import com.codenbugs.wallet.wallets.domain.model.WalletDomainEntity;
import lombok.AllArgsConstructor;
import lombok.Value;

import java.math.BigDecimal;
import java.util.UUID;

@Value
@AllArgsConstructor
public class DebitWalletCaseDto {
    UUID walletId;
    BigDecimal amount;
    String typeTransaction;

    public WalletDomainEntity toDomainEntity() {
        TransactionTargetType transactionTargetType = convertTargetType(this.typeTransaction);
        return new WalletDomainEntity(walletId, amount, transactionTargetType);
    }

    private TransactionTargetType convertTargetType(String targetType) {
        try {
            return TransactionTargetType.valueOf(targetType.toLowerCase());
        } catch (IllegalArgumentException | NullPointerException e) {
            throw new InvalidPropertyEntityDomain(
                    "El tipo de transaccion '" + targetType + "' no es válido. Valores permitidos: "
            );
        }
    }
}
