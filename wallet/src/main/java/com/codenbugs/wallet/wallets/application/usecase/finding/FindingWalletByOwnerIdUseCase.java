package com.codenbugs.wallet.wallets.application.usecase.finding;

import com.codenbugs.wallet.common.application.annotations.UseCase;
import com.codenbugs.wallet.common.application.exception.EntityNotFount;
import com.codenbugs.wallet.wallets.application.ports.input.FindingWalletByOwnerIdInputPort;
import com.codenbugs.wallet.wallets.application.ports.output.FindingWalletByOwnerIdOutputPort;
import com.codenbugs.wallet.wallets.domain.model.WalletDomainEntity;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

@UseCase
@RequiredArgsConstructor
public class FindingWalletByOwnerIdUseCase implements FindingWalletByOwnerIdInputPort {

    private final FindingWalletByOwnerIdOutputPort findingWalletByOwnerIdOutputPort;

    @Override
    public WalletDomainEntity findWalletByOwnerId(UUID ownerId) {
        return findingWalletByOwnerIdOutputPort.findWalletByOwnerId(ownerId)
                .orElseThrow((() -> new EntityNotFount("Cartera no encontrada para el ownerId proporcionado")));
    }
}
