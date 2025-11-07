package com.codenbugs.wallet.globalcost.application.usecase.updateglobalcost;

import com.codenbugs.wallet.globalCost.application.ports.output.FindingGlobalCostByIdOutputPort;
import com.codenbugs.wallet.globalCost.application.ports.output.UpdatingGlobalCostOutputPort;
import com.codenbugs.wallet.globalCost.application.usecase.updateglobalcost.UpdateGlobalCostDto;
import com.codenbugs.wallet.globalCost.application.usecase.updateglobalcost.UpdatingGlobalCostUseCase;
import com.codenbugs.wallet.globalCost.domain.enums.TypeCost;
import com.codenbugs.wallet.globalCost.domain.model.GlobalCostDomainEntity;
import com.codenbugs.wallet.common.application.exception.EntityNotFount;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class UpdatingGlobalCostUseCaseTest {
    @Mock
    private FindingGlobalCostByIdOutputPort findingGlobalCostByIdOutputPort;

    @Mock
    private UpdatingGlobalCostOutputPort updatingGlobalCostOutputPort;

    @InjectMocks
    private UpdatingGlobalCostUseCase updatingGlobalCostUseCase;

    private UUID existingId;
    private GlobalCostDomainEntity currentGlobalCost;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        existingId = UUID.randomUUID();
        currentGlobalCost = new GlobalCostDomainEntity(TypeCost.COST_PER_DAY_CINEMA, BigDecimal.valueOf(100));
    }

    @Test
    void shouldUpdateGlobalCostSuccessfully() {
        // Arrange
        UpdateGlobalCostDto dto = new UpdateGlobalCostDto(TypeCost.AD_BLOCK, BigDecimal.valueOf(200));

        // currentGlobalCost debe tener id existente
        currentGlobalCost = new GlobalCostDomainEntity(existingId, TypeCost.COST_PER_DAY_CINEMA, BigDecimal.valueOf(100));

        GlobalCostDomainEntity updatedDomain = new GlobalCostDomainEntity(existingId, dto.getTypeCost(), dto.getCost());

        when(findingGlobalCostByIdOutputPort.findingGlobalCostById(existingId))
                .thenReturn(Optional.of(currentGlobalCost));

        // Usar ArgumentMatchers.any() para domain
        when(updatingGlobalCostOutputPort.update(eq(existingId), any(GlobalCostDomainEntity.class)))
                .thenReturn(updatedDomain);

        // Act
        GlobalCostDomainEntity result = updatingGlobalCostUseCase.updateGlobalCost(existingId, dto);

        // Assert
        assertNotNull(result);
        assertEquals(updatedDomain.getTypeCost(), result.getTypeCost());
        assertEquals(updatedDomain.getCost(), result.getCost());

        verify(findingGlobalCostByIdOutputPort, times(1)).findingGlobalCostById(existingId);
        verify(updatingGlobalCostOutputPort, times(1)).update(eq(existingId), any(GlobalCostDomainEntity.class));
    }


    @Test
    void shouldThrowEntityNotFoundWhenGlobalCostDoesNotExist() {
        // Arrange
        UUID nonExistentId = UUID.randomUUID();
        UpdateGlobalCostDto dto = new UpdateGlobalCostDto(TypeCost.AD_BLOCK, BigDecimal.valueOf(200));

        when(findingGlobalCostByIdOutputPort.findingGlobalCostById(nonExistentId))
                .thenReturn(Optional.empty());

        // Act & Assert
        EntityNotFount ex = assertThrows(
                EntityNotFount.class,
                () -> updatingGlobalCostUseCase.updateGlobalCost(nonExistentId, dto)
        );
        assertTrue(ex.getMessage().contains("Costos no encontado para actualizar"));

        verify(findingGlobalCostByIdOutputPort, times(1)).findingGlobalCostById(nonExistentId);
        verifyNoInteractions(updatingGlobalCostOutputPort);
    }
}
