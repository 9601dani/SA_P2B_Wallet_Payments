package com.codenbugs.wallet.cinemapayment.application.usecase.create;

import com.codenbugs.wallet.cinemapayment.application.ports.input.CreatingCinemaPaymentInputPort;
import com.codenbugs.wallet.cinemapayment.application.ports.output.FindCinemaByIdOutputPort;
import com.codenbugs.wallet.cinemapayment.application.ports.output.StoringCinemaPaymentInputPort;
import com.codenbugs.wallet.cinemapayment.domain.CinemaPaymentDomainEntity;
import com.codenbugs.wallet.common.application.annotations.UseCase;
import com.codenbugs.wallet.common.application.exception.EntityNotFount;
import com.codenbugs.wallet.common.infrastructure.exception.BadRequestException;
import com.codenbugs.wallet.globalCost.domain.enums.TypeCost;
import com.codenbugs.wallet.transacctions.application.ports.output.CreatingTransactionOutputPort;
import com.codenbugs.wallet.transacctions.domain.enums.TransactionTargetType;
import com.codenbugs.wallet.transacctions.domain.models.TransactionDomainEntity;
import com.codenbugs.wallet.wallets.application.ports.output.BillNotificationEventPort;
import com.codenbugs.wallet.wallets.application.ports.output.FindingWalletByOwnerIdOutputPort;
import com.codenbugs.wallet.wallets.application.ports.output.UpdateBalanceWalletOutputPort;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;

@UseCase
@Validated
@RequiredArgsConstructor
public class CreatingCinemaPaymentUseCase implements CreatingCinemaPaymentInputPort {

    private final StoringCinemaPaymentInputPort storingCinemaPaymentInputPort;
    private final FindCinemaByIdOutputPort findCinemaByIdOutputPort;
    private final FindingWalletByOwnerIdOutputPort findingWalletByOwnerIdOutputPort;
    private final UpdateBalanceWalletOutputPort updateBalanceWalletOutputPort;
    private final CreatingTransactionOutputPort creatingTransactionOutputPort;
    private final BillNotificationEventPort billNotificationEventPort;


    @Override
    @Transactional
    public void createCinemaPayment(CreateCinemaPaymentCaseDto dto) {
        var cinemaPayment = dto.toDomainEntity();

        // obtener precio por dia de estancia del cine
        var globalCostOpt = findCinemaByIdOutputPort.findCinemaById(cinemaPayment.getCinemaId()).dailyCost();

        // multiplicar por numero de dias de estancia
        var totalCost = globalCostOpt.multiply(BigDecimal.valueOf(cinemaPayment.getDays()));


        // validar si hay dinero suficiente en el wallet del cine
        var walletOpt = findingWalletByOwnerIdOutputPort.findWalletByOwnerId(cinemaPayment.getCinemaId())
                .orElseThrow(() -> new EntityNotFount("Cartera digital no encontrado para el cine con ID: " + cinemaPayment.getCinemaId()));

        if (walletOpt.getBalance().compareTo(totalCost) < 0) {
            throw new BadRequestException("Fondos insuficientes en la cartera digital del cine ");
        }

        // descontar el dinero del wallet del cine
        var newBalance = walletOpt.getBalance().subtract(totalCost);

        // asignar precio al pago del cine
        CinemaPaymentDomainEntity newCinemaPayment = new CinemaPaymentDomainEntity( cinemaPayment.getCinemaId(),
                cinemaPayment.getDays(),
                cinemaPayment.getStartDate(),
                cinemaPayment.getEndDate(),
                totalCost);

        // registrar transaccion en el wallet del cine
        TransactionDomainEntity newTransaction = new TransactionDomainEntity(
                walletOpt.getId(),
                totalCost,
                TransactionTargetType.debit_cinema
        );

        // actualizar el balance del wallet
        updateBalanceWalletOutputPort.updateBalanceWallet(walletOpt.getId(), newBalance);

        // crear la transaccion
        var trxSaved = creatingTransactionOutputPort.createTransaction(newTransaction);

        // guardar el pago del cine
        storingCinemaPaymentInputPort.saveCinemaPayment(newCinemaPayment);

        billNotificationEventPort.billNotificationEvent(trxSaved, walletOpt);
    }
}
