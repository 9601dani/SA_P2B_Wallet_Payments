package com.codenbugs.wallet.globalcost.infrastructure.outputadapter.persistence;

import com.codenbugs.wallet.globalCost.domain.enums.TypeCost;
import com.codenbugs.wallet.globalCost.domain.model.GlobalCostDomainEntity;
import com.codenbugs.wallet.globalCost.infrastructure.outputadapter.persistence.GlobalCostRepositoryOutputAdapter;
import com.codenbugs.wallet.globalCost.infrastructure.outputadapter.persistence.mapper.GlobalCostMapperPersistence;
import com.codenbugs.wallet.globalCost.infrastructure.outputadapter.persistence.repository.GlobalCostDBRepository;
import com.codenbugs.wallet.globalCost.infrastructure.outputadapter.persistence.entity.GlobalCostDBEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class GlobalCostRepositoryOutputAdapterTest {
    @Mock
    private GlobalCostDBRepository repository;
    @Mock
    private GlobalCostMapperPersistence mapper;

    private GlobalCostRepositoryOutputAdapter adapter;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        adapter = new GlobalCostRepositoryOutputAdapter(repository, mapper);
    }

    @Test
    void shouldFindGlobalCostByType() {
        TypeCost typeCost = TypeCost.AD_BLOCK;
        GlobalCostDBEntity dbEntity = mock(GlobalCostDBEntity.class);
        GlobalCostDomainEntity domainEntity = new GlobalCostDomainEntity(UUID.randomUUID(), typeCost, BigDecimal.TEN);

        when(repository.findTopByTypeCostOrderByCreatedAtDesc(typeCost)).thenReturn(Optional.of(dbEntity));
        when(mapper.toDomain(dbEntity)).thenReturn(domainEntity);

        Optional<GlobalCostDomainEntity> result = adapter.findingGlobalCost(typeCost);

        assertTrue(result.isPresent());
        assertEquals(domainEntity, result.get());
        verify(repository, times(1)).findTopByTypeCostOrderByCreatedAtDesc(typeCost);
        verify(mapper, times(1)).toDomain(dbEntity);
    }

    @Test
    void shouldSaveGlobalCost() {
        GlobalCostDomainEntity domain = new GlobalCostDomainEntity(TypeCost.AD_BLOCK, BigDecimal.valueOf(50));
        GlobalCostDBEntity dbEntity = mock(GlobalCostDBEntity.class);

        when(mapper.toDbEntity(domain)).thenReturn(dbEntity);
        when(repository.save(dbEntity)).thenReturn(dbEntity);
        when(mapper.toDomain(dbEntity)).thenReturn(domain);

        GlobalCostDomainEntity result = adapter.saveGlobalCost(domain);

        assertEquals(domain, result);
        verify(repository, times(1)).save(dbEntity);
        verify(mapper, times(1)).toDomain(dbEntity);
    }

    @Test
    void shouldUpdateGlobalCost() {
        UUID id = UUID.randomUUID();
        GlobalCostDBEntity dbEntity = mock(GlobalCostDBEntity.class);
        GlobalCostDomainEntity updateDomain = new GlobalCostDomainEntity(TypeCost.AD_BLOCK, BigDecimal.valueOf(100));
        GlobalCostDomainEntity updatedDomain = new GlobalCostDomainEntity(id, TypeCost.AD_BLOCK, BigDecimal.valueOf(100));

        when(repository.findById(id)).thenReturn(Optional.of(dbEntity));
        when(mapper.toDomain(dbEntity)).thenReturn(updatedDomain);

        GlobalCostDomainEntity result = adapter.update(id, updateDomain);

        assertEquals(updatedDomain, result);
        verify(dbEntity).setTypeCost(updateDomain.getTypeCost());
        verify(dbEntity).setCost(updateDomain.getCost());
        verify(repository, times(1)).save(dbEntity);
        verify(mapper, times(1)).toDomain(dbEntity);
    }

    @Test
    void shouldThrowWhenUpdatingNonExistent() {
        UUID id = UUID.randomUUID();
        GlobalCostDomainEntity updateDomain = new GlobalCostDomainEntity(TypeCost.AD_BLOCK, BigDecimal.valueOf(100));

        when(repository.findById(id)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> adapter.update(id, updateDomain));
        verify(repository, times(1)).findById(id);
    }

    @Test
    void shouldFindGlobalCostById() {
        UUID id = UUID.randomUUID();
        GlobalCostDBEntity dbEntity = mock(GlobalCostDBEntity.class);
        GlobalCostDomainEntity domainEntity = new GlobalCostDomainEntity(id, TypeCost.AD_BLOCK, BigDecimal.valueOf(50));

        when(repository.findById(id)).thenReturn(Optional.of(dbEntity));
        when(mapper.toDomain(dbEntity)).thenReturn(domainEntity);

        Optional<GlobalCostDomainEntity> result = adapter.findingGlobalCostById(id);

        assertTrue(result.isPresent());
        assertEquals(domainEntity, result.get());
    }
}
