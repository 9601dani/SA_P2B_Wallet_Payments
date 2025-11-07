package com.codenbugs.wallet.wallets.infrastructure.event;

import com.codenbugs.wallet.wallets.application.ports.input.DebitWalletInputPort;
import com.codenbugs.wallet.wallets.application.ports.output.RevAdEventPort;
import com.codenbugs.wallet.wallets.application.usecase.debit.DebitWalletCaseDto;
import com.codenbugs.wallet.wallets.infrastructure.inputadapter.event.PayAdEventListener;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.slf4j.Logger;

import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;

import static org.mockito.Mockito.*;

public class PayAdEventListenerTest {
    @Mock
    private DebitWalletInputPort debitWalletInputPort;

    @Mock
    private RevAdEventPort revAdEventPort;

    @InjectMocks
    private PayAdEventListener

            payAdEventListener;

    private UUID walletId;
    private UUID adId;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        walletId = UUID.randomUUID();
        adId = UUID.randomUUID();
    }

    @Test
    void shouldProcessPaymentSuccessfully() {
        // Arrange
        Map<String, Object> payload = Map.of(
                "walletId", walletId.toString(),
                "adId", adId.toString(),
                "amount", "150.00",
                "typeTransaction", "debit_ad"
        );

        ArgumentCaptor<DebitWalletCaseDto> dtoCaptor = ArgumentCaptor.forClass(DebitWalletCaseDto.class);

        // Act
        payAdEventListener.handleAdPayment(payload);

        // Assert
        verify(debitWalletInputPort, times(1)).debitWallet(dtoCaptor.capture());
        verify(revAdEventPort, times(1)).revAdEvent("ACTIVE", adId, false, walletId);

        DebitWalletCaseDto capturedDto = dtoCaptor.getValue();
        assert capturedDto.getWalletId().equals(walletId);
        assert capturedDto.getAmount().compareTo(new BigDecimal("150.00")) == 0;
        assert capturedDto.getTypeTransaction().equals("debit_ad");
    }

    @Test
    void shouldRejectWhenWalletIdIsNull() {
        // Arrange
        Map<String, Object> payload = Map.of(
                "adId", adId.toString(),
                "amount", "100.00",
                "typeTransaction", "debit_ad"
        );

        // Act
        payAdEventListener.handleAdPayment(payload);

        // Assert
        verify(debitWalletInputPort, never()).debitWallet(any());
        verify(revAdEventPort, times(1)).revAdEvent(eq("REJECTED"), eq(adId), eq(false), isNull());
    }

    @Test
    void shouldRejectWhenDebitWalletThrowsException() {
        // Arrange
        Map<String, Object> payload = Map.of(
                "walletId", walletId.toString(),
                "adId", adId.toString(),
                "amount", "200.00",
                "typeTransaction", "debit_ad"
        );

        doThrow(new RuntimeException("Fondos insuficientes"))
                .when(debitWalletInputPort).debitWallet(any(DebitWalletCaseDto.class));

        // Act
        payAdEventListener.handleAdPayment(payload);

        // Assert
        verify(debitWalletInputPort, times(1)).debitWallet(any());
        verify(revAdEventPort, times(1))
                .revAdEvent(eq("REJECTED"), eq(adId), eq(false), eq(walletId));
    }
}
