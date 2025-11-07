package com.codenbugs.wallet.globalcost.application.usecase;

import com.codenbugs.wallet.common.application.exception.EntityNotFount;
import com.codenbugs.wallet.globalCost.application.ports.output.FindingGlobalCostOutputPort;
import com.codenbugs.wallet.globalCost.application.usecase.FindingGlobalCostCinemaUseCase;
import com.codenbugs.wallet.globalCost.domain.enums.TypeCost;
import com.codenbugs.wallet.globalCost.domain.model.GlobalCostDomainEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class FindingGlobalCostCinemaUseCaseTest {
    @Mock
    private FindingGlobalCostOutputPort findingGlobalCostOutputPort;

    private FindingGlobalCostCinemaUseCase findingGlobalCostCinemaUseCase;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        findingGlobalCostCinemaUseCase = new FindingGlobalCostCinemaUseCase(findingGlobalCostOutputPort);
    }

    @Test
    void shouldReturnGlobalCostWhenExists() {
        // Arrange
        UUID id = UUID.randomUUID();
        GlobalCostDomainEntity globalCost = new GlobalCostDomainEntity(id, TypeCost.COST_PER_DAY_CINEMA, BigDecimal.valueOf(100));
        when(findingGlobalCostOutputPort.findingGlobalCost(TypeCost.COST_PER_DAY_CINEMA))
                .thenReturn(Optional.of(globalCost));

        // Act
        GlobalCostDomainEntity result = findingGlobalCostCinemaUseCase.findingGlobalCost();

        // Assert
        assertNotNull(result);
        assertEquals(globalCost.getId(), result.getId());
        assertEquals(globalCost.getTypeCost(), result.getTypeCost());
        assertEquals(globalCost.getCost(), result.getCost());

        verify(findingGlobalCostOutputPort, times(1)).findingGlobalCost(TypeCost.COST_PER_DAY_CINEMA);
    }

    @Test
    void shouldThrowEntityNotFoundWhenGlobalCostDoesNotExist() {
        // Arrange
        when(findingGlobalCostOutputPort.findingGlobalCost(TypeCost.COST_PER_DAY_CINEMA))
                .thenReturn(Optional.empty());

        // Act & Assert
        EntityNotFount ex = assertThrows(EntityNotFount.class, () -> findingGlobalCostCinemaUseCase.findingGlobalCost());
        assertTrue(ex.getMessage().contains("No se ha configurado el costo global del cinema"));

        verify(findingGlobalCostOutputPort, times(1)).findingGlobalCost(TypeCost.COST_PER_DAY_CINEMA);
    }
}
