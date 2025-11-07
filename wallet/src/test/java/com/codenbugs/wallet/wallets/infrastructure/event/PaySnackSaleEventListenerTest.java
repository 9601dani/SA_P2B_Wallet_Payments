package com.codenbugs.wallet.wallets.infrastructure.event;

import com.codenbugs.wallet.wallets.application.ports.input.DebitWalletInputPort;
import com.codenbugs.wallet.wallets.application.ports.output.UpdateStateSnackSaleEventPort;
import com.codenbugs.wallet.wallets.application.usecase.debit.DebitWalletCaseDto;
import com.codenbugs.wallet.wallets.infrastructure.inputadapter.event.PaySnackSaleEventListener;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;
import static org.junit.jupiter.api.Assertions.assertThrows;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

public class PaySnackSaleEventListenerTest {
    @Mock
    private DebitWalletInputPort debitWalletInputPort;

    @Mock
    private UpdateStateSnackSaleEventPort revSnackSaleEventPort;

    @InjectMocks
    private PaySnackSaleEventListener paySnackSaleEventListener;

    private UUID walletId;
    private UUID snackSaleId;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        walletId = UUID.randomUUID();
        snackSaleId = UUID.randomUUID();
    }

    @Test
    void shouldProcessPaymentSuccessfully() {
        // Arrange
        Map<String, Object> payload = Map.of(
                "walletId", walletId.toString(),
                "amount", "50.00",
                "snackSaleId", snackSaleId.toString(),
                "createEventPayment", true,
                "typeTransaction", "snack_payment"
        );

        // Act
        paySnackSaleEventListener.handleSnackSalePayment(payload);

        // Assert
        ArgumentCaptor<DebitWalletCaseDto> dtoCaptor = ArgumentCaptor.forClass(DebitWalletCaseDto.class);
        verify(debitWalletInputPort, times(1)).debitWallet(dtoCaptor.capture());
        verify(revSnackSaleEventPort, times(1))
                .UpdateStateSnackSale(eq("PAID"), eq(snackSaleId), eq(false), eq(walletId));

        DebitWalletCaseDto capturedDto = dtoCaptor.getValue();
        assert capturedDto.getWalletId().equals(walletId);
        assert capturedDto.getAmount().equals(new BigDecimal("50.00"));
        assert capturedDto.getTypeTransaction().equals("snack_payment");
    }

    @Test
    void shouldRejectWhenWalletIdIsNull() {
        // Arrange
        Map<String, Object> payload = Map.of(
                "amount", "50.00",
                "snackSaleId", snackSaleId.toString(),
                "createEventPayment", true,
                "typeTransaction", "snack_payment"
        );

        // Act & Assert
        assertThrows(NullPointerException.class, () -> {
            paySnackSaleEventListener.handleSnackSalePayment(payload);
        });

        verify(debitWalletInputPort, never()).debitWallet(any());

        verifyNoInteractions(revSnackSaleEventPort);
    }


    @Test
    void shouldSendRejectedEventWhenDebitFails() {
        // Arrange
        Map<String, Object> payload = Map.of(
                "walletId", walletId.toString(),
                "amount", "50.00",
                "snackSaleId", snackSaleId.toString(),
                "createEventPayment", true,
                "typeTransaction", "snack_payment"
        );
        doThrow(new RuntimeException("Fondos insuficientes"))
                .when(debitWalletInputPort).debitWallet(any(DebitWalletCaseDto.class));

        // Act
        paySnackSaleEventListener.handleSnackSalePayment(payload);

        // Assert
        verify(debitWalletInputPort, times(1)).debitWallet(any(DebitWalletCaseDto.class));
        verify(revSnackSaleEventPort, times(1))
                .UpdateStateSnackSale(eq("REJECTED"), eq(snackSaleId), eq(false), eq(walletId));
    }

    @Test
    void shouldNotSendEventWhenSnackSaleIdMissing() {
        // Arrange
        Map<String, Object> payload = Map.of(
                "walletId", walletId.toString(),
                "amount", "50.00",
                "createEventPayment", true,
                "typeTransaction", "snack_payment"
        );

        // Act
        try {
            paySnackSaleEventListener.handleSnackSalePayment(payload);
        } catch (Exception ignored) {
        }

        // Assert
        verify(debitWalletInputPort, never()).debitWallet(any());
        verify(revSnackSaleEventPort, never()).UpdateStateSnackSale(any(), any(), anyBoolean(), any());
    }
}
