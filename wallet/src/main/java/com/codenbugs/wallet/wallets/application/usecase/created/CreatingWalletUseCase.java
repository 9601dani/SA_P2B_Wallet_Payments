package com.codenbugs.wallet.wallets.application.usecase.created;

import com.codenbugs.wallet.common.application.annotations.UseCase;
import com.codenbugs.wallet.common.application.exception.EntityAlreadyExistsException;
import com.codenbugs.wallet.wallets.application.ports.input.CreatingWalletInputPort;
import com.codenbugs.wallet.wallets.application.ports.output.CreatingWalletOutputPort;
import com.codenbugs.wallet.wallets.application.ports.output.FindingWalletByOwnerIdAndOwnerTypeOutputPort;
import com.codenbugs.wallet.wallets.domain.model.WalletDomainEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

@UseCase
@Validated
@RequiredArgsConstructor
public class CreatingWalletUseCase implements CreatingWalletInputPort {

    private final CreatingWalletOutputPort creatingWalletOutputPort;
    private final FindingWalletByOwnerIdAndOwnerTypeOutputPort findingWalletByOwnerIdAndOwnerTypeOutputPort;

    @Override
    @Transactional
    public void createWallet(CreateWalletCaseDto command) {

        WalletDomainEntity domainEntity = command.toDomainEntity();

        // validacion, existe wallet para ese ownerType y ownerId
        if (findingWalletByOwnerIdAndOwnerTypeOutputPort.findByOwnerIdAndOwnerType(domainEntity.getOwnerId(), domainEntity.getOwnerType()).isPresent()) {
            throw new EntityAlreadyExistsException("Cartera ya existe para el ownerId y ownerType proporcionados");
        }

        creatingWalletOutputPort.createWallet(domainEntity);
    }
}
