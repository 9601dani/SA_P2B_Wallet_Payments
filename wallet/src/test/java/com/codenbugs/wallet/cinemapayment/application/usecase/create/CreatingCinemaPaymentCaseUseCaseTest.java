package com.codenbugs.wallet.cinemapayment.application.usecase.create;

import com.codenbugs.wallet.cinemapayment.application.ports.output.FindCinemaByIdOutputPort;
import com.codenbugs.wallet.cinemapayment.application.ports.output.StoringCinemaPaymentInputPort;
import com.codenbugs.wallet.cinemapayment.domain.CinemaPaymentDomainEntity;
import com.codenbugs.wallet.cinemapayment.infrastructure.outputadapter.client.dto.CinemaResponseDto;
import com.codenbugs.wallet.common.application.exception.EntityNotFount;
import com.codenbugs.wallet.common.infrastructure.exception.BadRequestException;
import com.codenbugs.wallet.transacctions.application.ports.output.CreatingTransactionOutputPort;
import com.codenbugs.wallet.transacctions.domain.enums.TransactionTargetType;
import com.codenbugs.wallet.transacctions.domain.models.TransactionDomainEntity;
import com.codenbugs.wallet.wallets.application.ports.output.BillNotificationEventPort;
import com.codenbugs.wallet.wallets.application.ports.output.FindingWalletByOwnerIdOutputPort;
import com.codenbugs.wallet.wallets.application.ports.output.UpdateBalanceWalletOutputPort;
import com.codenbugs.wallet.wallets.domain.model.WalletDomainEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class CreatingCinemaPaymentCaseUseCaseTest {
    @Mock
    private StoringCinemaPaymentInputPort storingCinemaPaymentInputPort;

    @Mock
    private FindCinemaByIdOutputPort findCinemaByIdOutputPort;

    @Mock
    private FindingWalletByOwnerIdOutputPort findingWalletByOwnerIdOutputPort;

    @Mock
    private UpdateBalanceWalletOutputPort updateBalanceWalletOutputPort;

    @Mock
    private CreatingTransactionOutputPort creatingTransactionOutputPort;

    @Mock
    private BillNotificationEventPort billNotificationEventPort;

    @InjectMocks
    private CreatingCinemaPaymentUseCase creatingCinemaPaymentUseCase;

    private UUID cinemaId;
    private CreateCinemaPaymentCaseDto dto;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        cinemaId = UUID.randomUUID();
        dto = new CreateCinemaPaymentCaseDto(
                cinemaId,
                LocalDate.now(),
                LocalDate.now().plusDays(5)
        );
    }

    @Test
    void shouldCreateCinemaPaymentSuccessfully() {
        // Arrange
        var wallet = new WalletDomainEntity(UUID.randomUUID(), null, cinemaId, BigDecimal.valueOf(1000));
        var transaction = new TransactionDomainEntity(wallet.getId(), BigDecimal.valueOf(500), TransactionTargetType.debit_cinema);

        var cinemaResponse = mock(CinemaResponseDto.class);
        when(cinemaResponse.dailyCost()).thenReturn(BigDecimal.valueOf(100));
        when(findCinemaByIdOutputPort.findCinemaById(cinemaId)).thenReturn(cinemaResponse);

        when(findingWalletByOwnerIdOutputPort.findWalletByOwnerId(cinemaId))
                .thenReturn(Optional.of(wallet));

        when(creatingTransactionOutputPort.createTransaction(any(TransactionDomainEntity.class)))
                .thenReturn(transaction);

        // Act
        creatingCinemaPaymentUseCase.createCinemaPayment(dto);

        // Assert
        verify(updateBalanceWalletOutputPort).updateBalanceWallet(eq(wallet.getId()), any(BigDecimal.class));
        verify(creatingTransactionOutputPort).createTransaction(any(TransactionDomainEntity.class));
        verify(storingCinemaPaymentInputPort).saveCinemaPayment(any(CinemaPaymentDomainEntity.class));
        verify(billNotificationEventPort).billNotificationEvent(any(TransactionDomainEntity.class), eq(wallet));
    }

    @Test
    void shouldThrowExceptionWhenWalletNotFound() {
        // Arrange
        var cinemaResponse = mock(CinemaResponseDto.class);
        when(cinemaResponse.dailyCost()).thenReturn(BigDecimal.valueOf(100));
        when(findCinemaByIdOutputPort.findCinemaById(cinemaId)).thenReturn(cinemaResponse);

        when(findingWalletByOwnerIdOutputPort.findWalletByOwnerId(cinemaId))
                .thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(EntityNotFount.class, () -> creatingCinemaPaymentUseCase.createCinemaPayment(dto));
    }

    @Test
    void shouldThrowExceptionWhenInsufficientFunds() {
        // Arrange
        var wallet = new WalletDomainEntity(UUID.randomUUID(), null, cinemaId, BigDecimal.valueOf(200));

        var cinemaResponse = mock(CinemaResponseDto.class);
        when(cinemaResponse.dailyCost()).thenReturn(BigDecimal.valueOf(100));
        when(findCinemaByIdOutputPort.findCinemaById(cinemaId)).thenReturn(cinemaResponse);

        when(findingWalletByOwnerIdOutputPort.findWalletByOwnerId(cinemaId))
                .thenReturn(Optional.of(wallet));

        // Act & Assert
        assertThrows(BadRequestException.class, () -> creatingCinemaPaymentUseCase.createCinemaPayment(dto));
    }
}
