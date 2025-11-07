package com.codenbugs.wallet.wallets.application.usecase.created;

import com.codenbugs.wallet.common.application.exception.EntityAlreadyExistsException;
import com.codenbugs.wallet.wallets.application.ports.output.CreatingWalletOutputPort;
import com.codenbugs.wallet.wallets.application.ports.output.FindingWalletByOwnerIdAndOwnerTypeOutputPort;
import com.codenbugs.wallet.wallets.domain.enums.WalletTargetType;
import com.codenbugs.wallet.wallets.domain.model.WalletDomainEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class CreatingWalletUseCaseTest {
    @Mock
    private CreatingWalletOutputPort creatingWalletOutputPort;

    @Mock
    private FindingWalletByOwnerIdAndOwnerTypeOutputPort findingWalletOutputPort;

    @InjectMocks
    private CreatingWalletUseCase creatingWalletUseCase;

    private UUID ownerId;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        ownerId = UUID.randomUUID();
    }

    @Test
    void shouldCreateWalletSuccessfully() {
        // Arrange
        CreateWalletCaseDto caseDto = new CreateWalletCaseDto("USER", ownerId);

        when(findingWalletOutputPort.findByOwnerIdAndOwnerType(ownerId, WalletTargetType.user))
                .thenReturn(Optional.empty());

        // Act
        creatingWalletUseCase.createWallet(caseDto);

        // Assert
        verify(findingWalletOutputPort, times(1))
                .findByOwnerIdAndOwnerType(ownerId, WalletTargetType.user);

        ArgumentCaptor<WalletDomainEntity> captor = ArgumentCaptor.forClass(WalletDomainEntity.class);
        verify(creatingWalletOutputPort, times(1)).createWallet(captor.capture());

        WalletDomainEntity captured = captor.getValue();
        assertEquals(WalletTargetType.user, captured.getOwnerType());
        assertEquals(ownerId, captured.getOwnerId());
    }


    @Test
    void shouldThrowExceptionWhenWalletAlreadyExists() {
        // Arrange
        CreateWalletCaseDto caseDto = new CreateWalletCaseDto("USER", ownerId);
        WalletDomainEntity domainEntity = caseDto.toDomainEntity();

        when(findingWalletOutputPort.findByOwnerIdAndOwnerType(ownerId, WalletTargetType.user))
                .thenReturn(Optional.of(domainEntity));

        // Act & Assert
        EntityAlreadyExistsException exception = assertThrows(
                EntityAlreadyExistsException.class,
                () -> creatingWalletUseCase.createWallet(caseDto)
        );

        assertEquals("Cartera ya existe para el ownerId y ownerType proporcionados", exception.getMessage());
        verify(creatingWalletOutputPort, never()).createWallet(any());
    }
    @Test
    void shouldThrowExceptionWhenOwnerTypeIsInvalid() {
        // Arrange
        CreateWalletCaseDto caseDto = new CreateWalletCaseDto("INVALID_TYPE", ownerId);

        // Act & Assert
        assertThrows(
                com.codenbugs.wallet.common.application.exception.InvalidPropertyEntityDomain.class,
                () -> creatingWalletUseCase.createWallet(caseDto)
        );

        verifyNoInteractions(findingWalletOutputPort);
        verifyNoInteractions(creatingWalletOutputPort);
    }

}
