package com.codenbugs.wallet.wallets.application.usecase.recharge;

import com.codenbugs.wallet.common.application.exception.EntityNotFount;
import com.codenbugs.wallet.transacctions.application.ports.output.CreatingTransactionOutputPort;
import com.codenbugs.wallet.transacctions.domain.enums.TransactionTargetType;
import com.codenbugs.wallet.transacctions.domain.models.TransactionDomainEntity;
import com.codenbugs.wallet.wallets.application.ports.output.BillNotificationEventPort;
import com.codenbugs.wallet.wallets.application.ports.output.FindingWalletByIdOutputPort;
import com.codenbugs.wallet.wallets.application.ports.output.UpdateBalanceWalletOutputPort;
import com.codenbugs.wallet.wallets.domain.model.WalletDomainEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class RechargeWalletUseCaseTest {
    @Mock
    private UpdateBalanceWalletOutputPort updateBalanceWalletOutputPort;

    @Mock
    private FindingWalletByIdOutputPort findingWalletByIdOutputPort;

    @Mock
    private CreatingTransactionOutputPort creatingTransactionOutputPort;

    @Mock
    private BillNotificationEventPort billNotificationEventPort;

    private RechargeWalletUseCase rechargeWalletUseCase;

    private UUID walletId;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        rechargeWalletUseCase = new RechargeWalletUseCase(
                updateBalanceWalletOutputPort,
                findingWalletByIdOutputPort,
                creatingTransactionOutputPort,
                billNotificationEventPort
        );
        walletId = UUID.randomUUID();
    }

    @Test
    void shouldRechargeWalletSuccessfully() {
        // Arrange
        RechargeWalletCaseDto dto = new RechargeWalletCaseDto(walletId, BigDecimal.valueOf(100));
        WalletDomainEntity currentWallet = new WalletDomainEntity(walletId, BigDecimal.valueOf(50)); // balance actual
        TransactionDomainEntity savedTransaction = new TransactionDomainEntity(walletId, BigDecimal.valueOf(100), TransactionTargetType.recharge);

        when(findingWalletByIdOutputPort.findWalletById(walletId)).thenReturn(Optional.of(currentWallet));
        when(creatingTransactionOutputPort.createTransaction(any(TransactionDomainEntity.class))).thenReturn(savedTransaction);

        // Act
        rechargeWalletUseCase.rechargeWallet(dto);

        // Assert
        assertEquals(BigDecimal.valueOf(150), currentWallet.getBalance());

        verify(updateBalanceWalletOutputPort, times(1)).updateBalanceWallet(walletId, BigDecimal.valueOf(150));
        verify(creatingTransactionOutputPort, times(1)).createTransaction(any(TransactionDomainEntity.class));
        verify(billNotificationEventPort, times(1)).billNotificationEvent(savedTransaction, currentWallet);
        verify(findingWalletByIdOutputPort, times(1)).findWalletById(walletId);
    }

    @Test
    void shouldThrowEntityNotFoundWhenWalletDoesNotExist() {
        // Arrange
        RechargeWalletCaseDto dto = new RechargeWalletCaseDto(walletId, BigDecimal.valueOf(100));
        when(findingWalletByIdOutputPort.findWalletById(walletId)).thenReturn(Optional.empty());

        // Act & Assert
        EntityNotFount ex = assertThrows(EntityNotFount.class, () -> rechargeWalletUseCase.rechargeWallet(dto));
        assertTrue(ex.getMessage().contains(walletId.toString()));

        verifyNoInteractions(updateBalanceWalletOutputPort);
        verifyNoInteractions(creatingTransactionOutputPort);
        verifyNoInteractions(billNotificationEventPort);
        verify(findingWalletByIdOutputPort, times(1)).findWalletById(walletId);
    }
}
