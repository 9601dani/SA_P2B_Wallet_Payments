package com.codenbugs.wallet.globalcost.application.usecase.createglobalcost;

import com.codenbugs.wallet.common.application.exception.InvalidPropertyEntityDomain;
import com.codenbugs.wallet.globalCost.application.ports.output.StoringGlobalCostOutputPort;
import com.codenbugs.wallet.globalCost.application.usecase.createglobalcost.CreateGlobalCostDto;
import com.codenbugs.wallet.globalCost.application.usecase.createglobalcost.CreatingGlobalCostUseCase;
import com.codenbugs.wallet.globalCost.domain.enums.TypeCost;
import com.codenbugs.wallet.globalCost.domain.model.GlobalCostDomainEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.math.BigDecimal;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class CreatingGlobalCostUseCaseTest {
    @Mock
    private StoringGlobalCostOutputPort storingGlobalCostOutputPort;

    @InjectMocks
    private CreatingGlobalCostUseCase creatingGlobalCostUseCase;

    private CreateGlobalCostDto validDto;
    private GlobalCostDomainEntity savedEntity;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        validDto = new CreateGlobalCostDto(TypeCost.COST_PER_DAY_CINEMA, BigDecimal.valueOf(150.00));
        savedEntity = new GlobalCostDomainEntity(validDto.getTypeCost(), validDto.getCost());
    }

    @Test
    void shouldCreateGlobalCostSuccessfully() {
        // Arrange
        when(storingGlobalCostOutputPort.saveGlobalCost(any(GlobalCostDomainEntity.class)))
                .thenReturn(savedEntity);

        // Act
        GlobalCostDomainEntity result = creatingGlobalCostUseCase.createGlobalCost(validDto);

        // Assert
        assertEquals(savedEntity.getTypeCost(), result.getTypeCost());
        assertEquals(savedEntity.getCost(), result.getCost());

        verify(storingGlobalCostOutputPort, times(1))
                .saveGlobalCost(any(GlobalCostDomainEntity.class));
    }

    @Test
    void shouldThrowExceptionWhenCostIsZero() {
        // Arrange
        CreateGlobalCostDto dtoWithZeroCost = new CreateGlobalCostDto(TypeCost.COST_PER_DAY_CINEMA, BigDecimal.ZERO);

        // Act & Assert
        InvalidPropertyEntityDomain ex = assertThrows(
                InvalidPropertyEntityDomain.class,
                () -> creatingGlobalCostUseCase.createGlobalCost(dtoWithZeroCost)
        );
        assertTrue(ex.getMessage().contains("mayor a cero"));

        verifyNoInteractions(storingGlobalCostOutputPort);
    }

    @Test
    void shouldThrowExceptionWhenCostIsNegative() {
        // Arrange
        CreateGlobalCostDto dtoWithNegativeCost = new CreateGlobalCostDto(TypeCost.AD_BLOCK, BigDecimal.valueOf(-10));

        // Act & Assert
        InvalidPropertyEntityDomain ex = assertThrows(
                InvalidPropertyEntityDomain.class,
                () -> creatingGlobalCostUseCase.createGlobalCost(dtoWithNegativeCost)
        );
        assertTrue(ex.getMessage().contains("mayor a cero"));

        verifyNoInteractions(storingGlobalCostOutputPort);
    }

    @Test
    void shouldThrowExceptionWhenCostIsNull() {
        // Arrange
        CreateGlobalCostDto dtoWithNullCost = new CreateGlobalCostDto(TypeCost.AD_BLOCK, null);

        // Act & Assert
        InvalidPropertyEntityDomain ex = assertThrows(
                InvalidPropertyEntityDomain.class,
                () -> creatingGlobalCostUseCase.createGlobalCost(dtoWithNullCost)
        );
        assertTrue(ex.getMessage().contains("mayor a cero"));

        verifyNoInteractions(storingGlobalCostOutputPort);
    }
}
