package com.codenbugs.wallet.wallets.infrastructure.event;

import com.codenbugs.wallet.wallets.application.ports.input.DebitWalletInputPort;
import com.codenbugs.wallet.wallets.application.ports.output.UpdateStateTicketEventPort;
import com.codenbugs.wallet.wallets.application.usecase.debit.DebitWalletCaseDto;
import com.codenbugs.wallet.wallets.infrastructure.inputadapter.event.PayTicketEventListener;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PayTicketEventListenerTest {

    @Mock
    private DebitWalletInputPort debitWalletInputPort;

    @Mock
    private UpdateStateTicketEventPort updateStateTicketEventPort;

    @InjectMocks
    private PayTicketEventListener payTicketEventListener;

    private UUID walletId;
    private UUID ticketId;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        walletId = UUID.randomUUID();
        ticketId = UUID.randomUUID();
    }

    @Test
    void shouldProcessPaymentSuccessfully() {
        // Arrange
        Map<String, Object> payload = Map.of(
                "walletId", walletId.toString(),
                "ticketId", ticketId.toString(),
                "amount", "100.00",
                "typeTransaction", "ticket_payment"
        );

        // Act
        payTicketEventListener.handleNewTicket(payload);

        // Assert
        ArgumentCaptor<DebitWalletCaseDto> dtoCaptor = ArgumentCaptor.forClass(DebitWalletCaseDto.class);
        verify(debitWalletInputPort, times(1)).debitWallet(dtoCaptor.capture());
        verify(updateStateTicketEventPort, times(1))
                .updateStateTicketEvent("COMPLETED_PAYMENT", ticketId, false, walletId);

        DebitWalletCaseDto capturedDto = dtoCaptor.getValue();
        assert capturedDto.getWalletId().equals(walletId);
        assert capturedDto.getAmount().equals(new BigDecimal("100.00"));
        assert capturedDto.getTypeTransaction().equals("ticket_payment");
    }

    @Test
    void shouldSendRejectedEventWhenDebitFails() {
        // Arrange
        Map<String, Object> payload = Map.of(
                "walletId", walletId.toString(),
                "ticketId", ticketId.toString(),
                "amount", "100.00",
                "typeTransaction", "ticket_payment"
        );

        doThrow(new RuntimeException("Fondos insuficientes"))
                .when(debitWalletInputPort).debitWallet(any(DebitWalletCaseDto.class));

        // Act
        payTicketEventListener.handleNewTicket(payload);

        // Assert
        verify(debitWalletInputPort, times(1)).debitWallet(any(DebitWalletCaseDto.class));
        verify(updateStateTicketEventPort, times(1))
                .updateStateTicketEvent("REJECTED", ticketId, false, walletId);
    }

    @Test
    void shouldRejectWhenWalletIdIsNull() {
        // Arrange
        Map<String, Object> payload = Map.of(
                "ticketId", ticketId.toString(),
                "amount", "100.00",
                "typeTransaction", "ticket_payment"
        );

        // Act
        payTicketEventListener.handleNewTicket(payload);

        // Assert
        verify(debitWalletInputPort, never()).debitWallet(any());
        verifyNoInteractions(updateStateTicketEventPort);
    }

    @Test
    void shouldRejectWhenTicketIdIsNull() {
        // Arrange
        Map<String, Object> payload = Map.of(
                "walletId", walletId.toString(),
                "amount", "100.00",
                "typeTransaction", "ticket_payment"
        );

        // Act
        payTicketEventListener.handleNewTicket(payload);

        // Assert
        verify(debitWalletInputPort, never()).debitWallet(any());

        verify(updateStateTicketEventPort, times(1))
                .updateStateTicketEvent("REJECTED", null, false, walletId);
    }

}
