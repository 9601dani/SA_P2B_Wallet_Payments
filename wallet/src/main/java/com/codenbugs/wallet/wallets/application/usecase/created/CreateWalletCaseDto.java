package com.codenbugs.wallet.wallets.application.usecase.created;

import com.codenbugs.wallet.common.application.exception.InvalidPropertyEntityDomain;
import com.codenbugs.wallet.wallets.domain.enums.WalletTargetType;
import com.codenbugs.wallet.wallets.domain.model.WalletDomainEntity;
import lombok.AllArgsConstructor;
import lombok.Value;

import java.util.UUID;

@Value
@AllArgsConstructor
public class CreateWalletCaseDto {
    String ownerType;
    UUID ownerId;

    public WalletDomainEntity toDomainEntity() {
        WalletTargetType ownerType = convertTargetType(this.ownerType);
        return new WalletDomainEntity(ownerType, ownerId);
    }

    private WalletTargetType convertTargetType(String targetType) {
        try {
            return WalletTargetType.valueOf(targetType.toLowerCase());
        } catch (IllegalArgumentException | NullPointerException e) {
            throw new InvalidPropertyEntityDomain(
                    "El tipo de propietario '" + targetType + "' no es válido. Valores permitidos: "
            );
        }
    }
}
