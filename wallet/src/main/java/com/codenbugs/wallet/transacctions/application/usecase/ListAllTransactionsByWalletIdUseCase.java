package com.codenbugs.wallet.transacctions.application.usecase;

import com.codenbugs.wallet.common.application.annotations.UseCase;
import com.codenbugs.wallet.transacctions.application.ports.input.ListAllTransactionsByWalletIdInputPort;
import com.codenbugs.wallet.transacctions.application.ports.output.FindingAllTransactionsByWalletIdOutputPort;
import com.codenbugs.wallet.transacctions.domain.models.TransactionDomainEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@UseCase
@RequiredArgsConstructor
public class ListAllTransactionsByWalletIdUseCase implements ListAllTransactionsByWalletIdInputPort {

    private final FindingAllTransactionsByWalletIdOutputPort findingAllTransactionsByWalletIdOutputPort;

    @Override
    @Transactional(readOnly = true)
    public List<TransactionDomainEntity> listAllTransactionsByWalletId(UUID walletId) {
        return findingAllTransactionsByWalletIdOutputPort.findAllTransactionsByWalletId(walletId);
    }
}
