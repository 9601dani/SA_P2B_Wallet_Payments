package com.codenbugs.wallet.wallets.application.usecase.finding;

import com.codenbugs.wallet.common.application.exception.EntityNotFount;
import com.codenbugs.wallet.wallets.application.ports.output.FindingWalletByOwnerIdOutputPort;
import com.codenbugs.wallet.wallets.domain.enums.WalletTargetType;
import com.codenbugs.wallet.wallets.domain.model.WalletDomainEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class FindingWalletByOwnerIdUseCaseTest {
    @Mock
    private FindingWalletByOwnerIdOutputPort outputPort;

    @InjectMocks
    private FindingWalletByOwnerIdUseCase useCase;

    private UUID ownerId;
    private WalletDomainEntity wallet;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        ownerId = UUID.randomUUID();
        wallet = new WalletDomainEntity(ownerId, BigDecimal.valueOf(100), null);
    }

    @Test
    void shouldReturnWalletWhenFound() {
        // Arrange
        WalletDomainEntity wallet = new WalletDomainEntity(WalletTargetType.user, ownerId);

        when(outputPort.findWalletByOwnerId(ownerId)).thenReturn(Optional.of(wallet));

        // Act
        WalletDomainEntity result = useCase.findWalletByOwnerId(ownerId);

        // Assert
        assertNotNull(result);
        assertEquals(ownerId, result.getOwnerId());
        verify(outputPort, times(1)).findWalletByOwnerId(ownerId);
    }

    @Test
    void shouldThrowEntityNotFountWhenWalletDoesNotExist() {
        // Arrange
        when(outputPort.findWalletByOwnerId(ownerId)).thenReturn(Optional.empty());

        // Act & Assert
        EntityNotFount ex = assertThrows(EntityNotFount.class, () -> useCase.findWalletByOwnerId(ownerId));
        assertTrue(ex.getMessage().contains("Cartera no encontrada"));
        verify(outputPort, times(1)).findWalletByOwnerId(ownerId);
    }
}
