package com.codenbugs.wallet.globalcost.application.usecase.findbyid;

import com.codenbugs.wallet.globalCost.application.ports.output.FindingGlobalCostByIdOutputPort;
import com.codenbugs.wallet.globalCost.application.usecase.findbyid.FindingGlobalCostByIdUseCase;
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

public class FindingGlovalCostByIdUseCaseTest {
    @Mock
    private FindingGlobalCostByIdOutputPort findingGlobalCostByIdOutputPort;

    @InjectMocks
    private FindingGlobalCostByIdUseCase findingGlobalCostByIdUseCase;

    private UUID existingId;
    private GlobalCostDomainEntity existingGlobalCost;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        existingId = UUID.randomUUID();
        existingGlobalCost = new GlobalCostDomainEntity(existingId, TypeCost.COST_PER_DAY_CINEMA, BigDecimal.valueOf(150));
    }

    @Test
    void shouldReturnGlobalCostWhenFound() {
        // Arrange
        when(findingGlobalCostByIdOutputPort.findingGlobalCostById(existingId))
                .thenReturn(Optional.of(existingGlobalCost));

        // Act
        GlobalCostDomainEntity result = findingGlobalCostByIdUseCase.findingGlobalCostById(existingId);

        // Assert
        assertNotNull(result);
        assertEquals(existingGlobalCost.getId(), result.getId());
        assertEquals(existingGlobalCost.getTypeCost(), result.getTypeCost());
        assertEquals(existingGlobalCost.getCost(), result.getCost());

        verify(findingGlobalCostByIdOutputPort, times(1)).findingGlobalCostById(existingId);
    }

    @Test
    void shouldThrowEntityNotFoundWhenGlobalCostDoesNotExist() {
        // Arrange
        UUID nonExistentId = UUID.randomUUID();
        when(findingGlobalCostByIdOutputPort.findingGlobalCostById(nonExistentId))
                .thenReturn(Optional.empty());

        // Act & Assert
        EntityNotFount ex = assertThrows(
                EntityNotFount.class,
                () -> findingGlobalCostByIdUseCase.findingGlobalCostById(nonExistentId)
        );
        assertTrue(ex.getMessage().contains("Costos Globales sin Cine registrado"));

        verify(findingGlobalCostByIdOutputPort, times(1)).findingGlobalCostById(nonExistentId);
    }
}
