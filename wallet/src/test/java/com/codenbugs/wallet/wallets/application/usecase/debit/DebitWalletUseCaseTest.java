package com.codenbugs.wallet.wallets.application.usecase.debit;
import com.codenbugs.wallet.common.application.exception.EntityNotFount;
import com.codenbugs.wallet.common.infrastructure.exception.BadRequestException;
import com.codenbugs.wallet.transacctions.application.ports.output.CreatingTransactionOutputPort;
import com.codenbugs.wallet.transacctions.domain.models.TransactionDomainEntity;
import com.codenbugs.wallet.wallets.application.ports.output.BillNotificationEventPort;
import com.codenbugs.wallet.wallets.application.ports.output.FindingWalletByIdOutputPort;
import com.codenbugs.wallet.wallets.application.ports.output.UpdateBalanceWalletOutputPort;
import com.codenbugs.wallet.wallets.domain.model.WalletDomainEntity;
import com.codenbugs.wallet.transacctions.domain.enums.TransactionTargetType;
import com.codenbugs.wallet.common.application.exception.InvalidPropertyEntityDomain;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class DebitWalletUseCaseTest {
    @Mock
    private FindingWalletByIdOutputPort findingWalletByIdOutputPort;

    @Mock
    private CreatingTransactionOutputPort creatingTransactionOutputPort;

    @Mock
    private UpdateBalanceWalletOutputPort updateBalanceWalletOutputPort;

    @Mock
    private BillNotificationEventPort billNotificationEventPort;

    @InjectMocks
    private DebitWalletUseCase debitWalletUseCase;

    private UUID walletId;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        walletId = UUID.randomUUID();
    }

    @Test
    void shouldDebitWalletSuccessfully() {
        // Arrange
        DebitWalletCaseDto caseDto = new DebitWalletCaseDto(walletId, BigDecimal.valueOf(50), "debit_ticket");
        WalletDomainEntity wallet = new WalletDomainEntity(walletId, BigDecimal.valueOf(100), TransactionTargetType.debit_ticket);

        when(findingWalletByIdOutputPort.findWalletById(walletId)).thenReturn(Optional.of(wallet));
        when(creatingTransactionOutputPort.createTransaction(any(TransactionDomainEntity.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        debitWalletUseCase.debitWallet(caseDto);

        // Assert
        assertEquals(BigDecimal.valueOf(50), wallet.getBalance());
        verify(updateBalanceWalletOutputPort, times(1)).updateBalanceWallet(walletId, BigDecimal.valueOf(50));
        verify(creatingTransactionOutputPort, times(1)).createTransaction(any(TransactionDomainEntity.class));
        verify(billNotificationEventPort, times(1)).billNotificationEvent(any(), eq(wallet));
    }


    @Test
    void shouldThrowBadRequestWhenInsufficientFunds() {
        // Arrange
        DebitWalletCaseDto caseDto = new DebitWalletCaseDto(walletId, BigDecimal.valueOf(200), "debit_ticket");
        WalletDomainEntity wallet = new WalletDomainEntity(walletId, BigDecimal.valueOf(100), TransactionTargetType.debit_ticket);

        when(findingWalletByIdOutputPort.findWalletById(walletId)).thenReturn(Optional.of(wallet));

        // Act & Assert
        BadRequestException ex = assertThrows(BadRequestException.class, () -> debitWalletUseCase.debitWallet(caseDto));
        assertEquals("Fondos insuficientes en la cartera para debitar el monto solicitado.", ex.getMessage());

        verifyNoInteractions(creatingTransactionOutputPort);
        verifyNoInteractions(billNotificationEventPort);
        verify(updateBalanceWalletOutputPort, never()).updateBalanceWallet(any(), any());
    }

    @Test
    void shouldThrowEntityNotFoundWhenWalletDoesNotExist() {
        // Arrange
        DebitWalletCaseDto caseDto = new DebitWalletCaseDto(walletId, BigDecimal.valueOf(50), "debit_ticket");

        when(findingWalletByIdOutputPort.findWalletById(walletId)).thenReturn(Optional.empty());

        // Act & Assert
        EntityNotFount ex = assertThrows(EntityNotFount.class, () -> debitWalletUseCase.debitWallet(caseDto));
        assertTrue(ex.getMessage().contains(walletId.toString()));

        verifyNoInteractions(creatingTransactionOutputPort);
        verifyNoInteractions(billNotificationEventPort);
        verify(updateBalanceWalletOutputPort, never()).updateBalanceWallet(any(), any());
    }


    @Test
    void shouldThrowInvalidPropertyEntityDomainForInvalidTransactionType() {
        // Arrange
        DebitWalletCaseDto caseDto = new DebitWalletCaseDto(walletId, BigDecimal.valueOf(50), "INVALID_TYPE");

        // Act & Assert
        assertThrows(InvalidPropertyEntityDomain.class, () -> debitWalletUseCase.debitWallet(caseDto));

        verifyNoInteractions(findingWalletByIdOutputPort);
        verifyNoInteractions(creatingTransactionOutputPort);
        verifyNoInteractions(updateBalanceWalletOutputPort);
        verifyNoInteractions(billNotificationEventPort);
    }
}
