package com.codenbugs.wallet.wallets.infrastructure.event;

import com.codenbugs.wallet.wallets.application.ports.input.CreatingWalletInputPort;
import com.codenbugs.wallet.wallets.application.usecase.created.CreateWalletCaseDto;
import com.codenbugs.wallet.wallets.infrastructure.inputadapter.event.CreateWalletEventListener;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Map;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class CreateWalletEventListenerTest {
    @Mock
    private CreatingWalletInputPort creatingWalletInputPort;

    @InjectMocks
    private CreateWalletEventListener createWalletEventListener;

    private UUID ownerId;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        ownerId = UUID.randomUUID();
    }

    @Test
    void shouldCreateWalletWhenValidPayload() {
        // Arrange
        Map<String, Object> payload = Map.of(
                "ownerType", "CINEMA",
                "ownerId", ownerId.toString()
        );

        ArgumentCaptor<CreateWalletCaseDto> dtoCaptor = ArgumentCaptor.forClass(CreateWalletCaseDto.class);

        // Act
        createWalletEventListener.handleCreateWallet(payload);

        // Assert
        verify(creatingWalletInputPort, times(1)).createWallet(dtoCaptor.capture());
        CreateWalletCaseDto capturedDto = dtoCaptor.getValue();

        assertEquals("CINEMA", capturedDto.getOwnerType());
        assertEquals(ownerId, capturedDto.getOwnerId());
    }

    @Test
    void shouldHandleExceptionGracefullyWhenInvalidUUID() {
        // Arrange
        Map<String, Object> payload = Map.of(
                "ownerType", "CINEMA",
                "ownerId", "invalid-uuid"
        );

        // Act
        createWalletEventListener.handleCreateWallet(payload);

        // Assert
        verify(creatingWalletInputPort, never()).createWallet(any());
    }

    @Test
    void shouldHandleExceptionGracefullyWhenMissingData() {
        // Arrange
        Map<String, Object> payload = Map.of(
                "ownerType", "CINEMA"
        );

        // Act
        createWalletEventListener.handleCreateWallet(payload);

        // Assert
        verify(creatingWalletInputPort, never()).createWallet(any());
    }
}
