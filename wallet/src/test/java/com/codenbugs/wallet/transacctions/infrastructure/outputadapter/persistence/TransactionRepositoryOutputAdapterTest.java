package com.codenbugs.wallet.transacctions.infrastructure.outputadapter.persistence;

import com.codenbugs.wallet.transacctions.domain.enums.TransactionTargetType;
import com.codenbugs.wallet.transacctions.domain.models.TransactionDomainEntity;
import com.codenbugs.wallet.transacctions.infrastructure.outputadapter.persistence.TransactionRepositoryOutputAdapter;
import com.codenbugs.wallet.transacctions.infrastructure.outputadapter.persistence.entity.TransactionDBEntity;
import com.codenbugs.wallet.transacctions.infrastructure.outputadapter.persistence.mapper.TransactionPersistenceMapper;
import com.codenbugs.wallet.transacctions.infrastructure.outputadapter.persistence.repository.TransactionDBRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class TransactionRepositoryOutputAdapterTest {
    private TransactionDBRepository transactionDBRepository;
    private TransactionPersistenceMapper transactionPersistenceMapper;
    private TransactionRepositoryOutputAdapter adapter;

    @BeforeEach
    void setUp() {
        transactionDBRepository = mock(TransactionDBRepository.class);
        transactionPersistenceMapper = mock(TransactionPersistenceMapper.class);
        adapter = new TransactionRepositoryOutputAdapter(transactionDBRepository, transactionPersistenceMapper);
    }

    @Test
    void shouldCreateTransactionSuccessfully() {
        // Arrange
        UUID walletId = UUID.randomUUID();
        TransactionDomainEntity domainEntity = new TransactionDomainEntity(walletId, BigDecimal.valueOf(100), TransactionTargetType.recharge);
        TransactionDBEntity dbEntity = new TransactionDBEntity(); // Simulamos DB entity
        TransactionDomainEntity expectedDomainEntity = domainEntity;

        when(transactionPersistenceMapper.toDbEntity(domainEntity)).thenReturn(dbEntity);
        when(transactionDBRepository.save(dbEntity)).thenReturn(dbEntity);
        when(transactionPersistenceMapper.toDomainEntity(dbEntity)).thenReturn(expectedDomainEntity);

        // Act
        TransactionDomainEntity result = adapter.createTransaction(domainEntity);

        // Assert
        assertNotNull(result);
        assertEquals(expectedDomainEntity, result);
        verify(transactionPersistenceMapper, times(1)).toDbEntity(domainEntity);
        verify(transactionDBRepository, times(1)).save(dbEntity);
        verify(transactionPersistenceMapper, times(1)).toDomainEntity(dbEntity);
    }

    @Test
    void shouldReturnListOfTransactionsByWalletId() {
        // Arrange
        UUID walletId = UUID.randomUUID();
        var dbEntity1 = mock(TransactionDBEntity.class);
        var dbEntity2 = mock(TransactionDBEntity.class);

        var domainEntity1 = new TransactionDomainEntity(walletId, BigDecimal.valueOf(50), TransactionTargetType.debit_snack);
        var domainEntity2 = new TransactionDomainEntity(walletId, BigDecimal.valueOf(75), TransactionTargetType.recharge);

        when(transactionDBRepository.findAllByWalletId(walletId)).thenReturn(List.of(dbEntity1, dbEntity2));
        when(transactionPersistenceMapper.toDomainEntity(dbEntity1)).thenReturn(domainEntity1);
        when(transactionPersistenceMapper.toDomainEntity(dbEntity2)).thenReturn(domainEntity2);

        // Act
        List<TransactionDomainEntity> result = adapter.findAllTransactionsByWalletId(walletId);

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());

        // Compara por campos, no por objeto
        assertEquals(domainEntity1.getWalletId(), result.get(0).getWalletId());
        assertEquals(domainEntity1.getAmount(), result.get(0).getAmount());
        assertEquals(domainEntity1.getTransactionType(), result.get(0).getTransactionType());

        assertEquals(domainEntity2.getWalletId(), result.get(1).getWalletId());
        assertEquals(domainEntity2.getAmount(), result.get(1).getAmount());
        assertEquals(domainEntity2.getTransactionType(), result.get(1).getTransactionType());

        verify(transactionDBRepository, times(1)).findAllByWalletId(walletId);
        verify(transactionPersistenceMapper, times(1)).toDomainEntity(dbEntity1);
        verify(transactionPersistenceMapper, times(1)).toDomainEntity(dbEntity2);
    }

}
