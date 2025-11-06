package com.codenbugs.wallet.wallets.application.usecase.recharge;

import com.codenbugs.wallet.common.application.annotations.UseCase;
import com.codenbugs.wallet.common.application.exception.EntityNotFount;
import com.codenbugs.wallet.transacctions.application.ports.output.CreatingTransactionOutputPort;
import com.codenbugs.wallet.transacctions.domain.enums.TransactionTargetType;
import com.codenbugs.wallet.transacctions.domain.models.TransactionDomainEntity;
import com.codenbugs.wallet.wallets.application.ports.input.RechargeWalletInputPort;
import com.codenbugs.wallet.wallets.application.ports.output.BillNotificationEventPort;
import com.codenbugs.wallet.wallets.application.ports.output.FindingWalletByIdOutputPort;
import com.codenbugs.wallet.wallets.application.ports.output.UpdateBalanceWalletOutputPort;
import com.codenbugs.wallet.wallets.domain.model.WalletDomainEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

@UseCase
@Validated
@RequiredArgsConstructor
public class RechargeWalletUseCase implements RechargeWalletInputPort {

    private final UpdateBalanceWalletOutputPort updateBalanceWalletOutputPort;
    private final FindingWalletByIdOutputPort findingWalletByIdOutputPort;
    private final CreatingTransactionOutputPort creatingTransactionOutputPort;
    private final TransactionTargetType transactionType = TransactionTargetType.recharge;
    private final BillNotificationEventPort billNotificationEventPort;

    @Override
    @Transactional
    public void rechargeWallet(RechargeWalletCaseDto dto) {
        WalletDomainEntity domainEntity = dto.toDomainEntity();

        // buscar si existe la wallet y obtener el balance actual
        WalletDomainEntity currentWallet = findingWalletByIdOutputPort.findWalletById(domainEntity.getId())
                .orElseThrow(() -> new EntityNotFount("La Cartera con  ID " + domainEntity.getId() + " no existe."));

        // luego sumar el monto de la recarga al balance actual
        currentWallet.setBalance(currentWallet.getBalance().add(domainEntity.getBalance()));

        updateBalanceWalletOutputPort.updateBalanceWallet(currentWallet.getId(), currentWallet.getBalance());

        // crear la transacción de recarga
        TransactionDomainEntity transaction = new TransactionDomainEntity(
                currentWallet.getId(),
                domainEntity.getBalance(),
                transactionType
        );

        TransactionDomainEntity trxSaved = creatingTransactionOutputPort.createTransaction(transaction);
        billNotificationEventPort.billNotificationEvent(trxSaved, currentWallet);
    }
}
