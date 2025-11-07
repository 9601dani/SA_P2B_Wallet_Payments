package com.codenbugs.wallet.wallets.application.usecase.debit;

import com.codenbugs.wallet.common.application.annotations.UseCase;
import com.codenbugs.wallet.common.application.exception.EntityNotFount;
import com.codenbugs.wallet.common.infrastructure.exception.BadRequestException;
import com.codenbugs.wallet.transacctions.application.ports.output.CreatingTransactionOutputPort;
import com.codenbugs.wallet.transacctions.domain.models.TransactionDomainEntity;
import com.codenbugs.wallet.wallets.application.ports.input.DebitWalletInputPort;
import com.codenbugs.wallet.wallets.application.ports.output.BillNotificationEventPort;
import com.codenbugs.wallet.wallets.application.ports.output.FindingWalletByIdOutputPort;
import com.codenbugs.wallet.wallets.application.ports.output.UpdateBalanceWalletOutputPort;
import com.codenbugs.wallet.wallets.application.ports.output.WalletPaymentEventPort;
import com.codenbugs.wallet.wallets.domain.model.WalletDomainEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

@UseCase
@Validated
@RequiredArgsConstructor
public class DebitWalletUseCase implements DebitWalletInputPort {

    private final FindingWalletByIdOutputPort findingWalletByIdOutputPort;
    private final CreatingTransactionOutputPort creatingTransactionOutputPort;
    private final UpdateBalanceWalletOutputPort updateBalanceWalletOutputPort;
    private final BillNotificationEventPort billNotificationEventPort;
    private final WalletPaymentEventPort walletPaymentEventPort;

    @Override
    @Transactional
    public void debitWallet(DebitWalletCaseDto debitWalletCaseDto) {
        WalletDomainEntity domainEntity = debitWalletCaseDto.toDomainEntity();

        // buscar si existe la wallet y obtener el balance actual
        WalletDomainEntity currentWallet = findingWalletByIdOutputPort.findWalletById(domainEntity.getId())
                .orElseThrow(() -> new EntityNotFount("La Cartera con  ID " + domainEntity.getId() + " no existe."));

        // validar que el balance sea suficiente para debitar
        if (currentWallet.getBalance().compareTo(domainEntity.getBalance()) < 0) {
            throw new BadRequestException("Fondos insuficientes en la cartera para debitar el monto solicitado.");
        }

        // luego restar el monto del débito al balance actual
        currentWallet.setBalance(currentWallet.getBalance().subtract(domainEntity.getBalance()));

        updateBalanceWalletOutputPort.updateBalanceWallet(currentWallet.getId(), currentWallet.getBalance());

        // crear la transacción del débito
        TransactionDomainEntity transaction = new TransactionDomainEntity(
                currentWallet.getId(),
                domainEntity.getBalance(),
                domainEntity.getTypeTransaction()
        );

        TransactionDomainEntity trxSaved = creatingTransactionOutputPort.createTransaction(transaction);
        billNotificationEventPort.billNotificationEvent(trxSaved, currentWallet);

        if ("debit_ad".equalsIgnoreCase(domainEntity.getTypeTransaction().name())) {
            walletPaymentEventPort.publishWalletPaymentCompleted(trxSaved, currentWallet);
        }
    }
}
