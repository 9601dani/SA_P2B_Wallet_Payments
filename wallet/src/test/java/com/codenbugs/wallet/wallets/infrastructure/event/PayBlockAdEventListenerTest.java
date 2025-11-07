package com.codenbugs.wallet.wallets.infrastructure.event;
import com.codenbugs.wallet.wallets.application.ports.input.DebitWalletInputPort;
import com.codenbugs.wallet.wallets.application.ports.output.RevBlockAdEventPort;
import com.codenbugs.wallet.wallets.application.usecase.debit.DebitWalletCaseDto;
import com.codenbugs.wallet.wallets.infrastructure.inputadapter.event.PayBlockAdEventListener;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;

import static org.mockito.Mockito.*;

public class PayBlockAdEventListenerTest {
    @Mock
    private DebitWalletInputPort debitWalletInputPort;

    @Mock
    private RevBlockAdEventPort revBlockAdEventPort;

    @InjectMocks
    private PayBlockAdEventListener payBlockAdEventListener;

    private UUID walletId;
    private UUID adBlockId;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        walletId = UUID.randomUUID();
        adBlockId = UUID.randomUUID();
    }

    @Test
    void shouldProcessBlockAdPaymentSuccessfully() {
        // Arrange
        Map<String, Object> payload = Map.of(
                "walletId", walletId.toString(),
                "adBlockId", adBlockId.toString(),
                "amount", "300.50",
                "typeTransaction", "debit_block_ad"
        );

        ArgumentCaptor<DebitWalletCaseDto> dtoCaptor = ArgumentCaptor.forClass(DebitWalletCaseDto.class);

        // Act
        payBlockAdEventListener.handleNewShowTime(payload);

        // Assert
        verify(debitWalletInputPort, times(1)).debitWallet(dtoCaptor.capture());
        verify(revBlockAdEventPort, times(1))
                .revBlockAdEvent("ACTIVE", adBlockId, false, walletId);

        DebitWalletCaseDto capturedDto = dtoCaptor.getValue();
        assert capturedDto.getWalletId().equals(walletId);
        assert capturedDto.getAmount().compareTo(new BigDecimal("300.50")) == 0;
        assert capturedDto.getTypeTransaction().equals("debit_block_ad");
    }

    @Test
    void shouldSendRejectedEventWhenDebitWalletFails() {
        // Arrange
        Map<String, Object> payload = Map.of(
                "walletId", walletId.toString(),
                "adBlockId", adBlockId.toString(),
                "amount", "250.00",
                "typeTransaction", "debit_block_ad"
        );

        doThrow(new RuntimeException("Fondos insuficientes"))
                .when(debitWalletInputPort)
                .debitWallet(any(DebitWalletCaseDto.class));

        // Act
        payBlockAdEventListener.handleNewShowTime(payload);

        // Assert
        verify(debitWalletInputPort, times(1)).debitWallet(any());
        verify(revBlockAdEventPort, times(1))
                .revBlockAdEvent("REJECTED", adBlockId, false, walletId);
    }

    @Test
    void shouldNotThrowWhenAdBlockIdIsMissing() {
        // Arrange
        Map<String, Object> payload = Map.of(
                "walletId", walletId.toString(),
                "amount", "100.00",
                "typeTransaction", "debit_block_ad"
        );

        // Act
        payBlockAdEventListener.handleNewShowTime(payload);

        // Assert
        verify(revBlockAdEventPort, times(1))
                .revBlockAdEvent(eq("REJECTED"), isNull(), eq(false), eq(walletId));
    }
}
