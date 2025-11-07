package com.codenbugs.wallet.transacctions.application.usecase;

import com.codenbugs.wallet.transacctions.application.ports.output.FindingAllTransactionsByWalletIdOutputPort;
import com.codenbugs.wallet.transacctions.application.usecase.ListAllTransactionsByWalletIdUseCase;
import com.codenbugs.wallet.transacctions.domain.enums.TransactionTargetType;
import com.codenbugs.wallet.transacctions.domain.models.TransactionDomainEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class ListAllTransactionsByWalletIdUseCaseTest {
    @Mock
    private FindingAllTransactionsByWalletIdOutputPort findingAllTransactionsByWalletIdOutputPort;

    private ListAllTransactionsByWalletIdUseCase useCase;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        useCase = new ListAllTransactionsByWalletIdUseCase(findingAllTransactionsByWalletIdOutputPort);
    }

    @Test
    void shouldReturnListOfTransactions() {
        // Arrange
        UUID walletId = UUID.randomUUID();
        TransactionDomainEntity tx1 = new TransactionDomainEntity(walletId, BigDecimal.valueOf(50), TransactionTargetType.recharge);
        TransactionDomainEntity tx2 = new TransactionDomainEntity(walletId, BigDecimal.valueOf(100), TransactionTargetType.debit_snack);

        when(findingAllTransactionsByWalletIdOutputPort.findAllTransactionsByWalletId(walletId))
                .thenReturn(List.of(tx1, tx2));

        // Act
        List<TransactionDomainEntity> result = useCase.listAllTransactionsByWalletId(walletId);

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals(tx1, result.get(0));
        assertEquals(tx2, result.get(1));

        verify(findingAllTransactionsByWalletIdOutputPort, times(1))
                .findAllTransactionsByWalletId(walletId);
    }

    @Test
    void shouldReturnEmptyListWhenNoTransactions() {
        // Arrange
        UUID walletId = UUID.randomUUID();
        when(findingAllTransactionsByWalletIdOutputPort.findAllTransactionsByWalletId(walletId))
                .thenReturn(List.of());

        // Act
        List<TransactionDomainEntity> result = useCase.listAllTransactionsByWalletId(walletId);

        // Assert
        assertNotNull(result);
        assertTrue(result.isEmpty());

        verify(findingAllTransactionsByWalletIdOutputPort, times(1))
                .findAllTransactionsByWalletId(walletId);
    }
}
