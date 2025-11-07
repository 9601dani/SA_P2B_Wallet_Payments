package com.codenbugs.wallet.transacctions.infrastructure.inputadapter.rest;

import com.codenbugs.wallet.transacctions.application.ports.input.ListAllTransactionsByWalletIdInputPort;
import com.codenbugs.wallet.transacctions.domain.enums.TransactionTargetType;
import com.codenbugs.wallet.transacctions.domain.models.TransactionDomainEntity;
import com.codenbugs.wallet.transacctions.infrastructure.inputadapter.dto.TransactionResponseDto;
import com.codenbugs.wallet.transacctions.infrastructure.inputadapter.mapper.TransactionRestMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.http.ResponseEntity;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class TransactionControllerAdapterTest {
    private ListAllTransactionsByWalletIdInputPort listAllTransactionsByWalletIdInputPort;
    private TransactionRestMapper transactionRestMapper;
    private TransactionControllerAdapter controller;

    @BeforeEach
    void setUp() {
        listAllTransactionsByWalletIdInputPort = mock(ListAllTransactionsByWalletIdInputPort.class);
        transactionRestMapper = mock(TransactionRestMapper.class);
        controller = new TransactionControllerAdapter(transactionRestMapper, listAllTransactionsByWalletIdInputPort);
    }

    @Test
    void shouldReturnListOfTransactions() {
        // Arrange
        UUID walletId = UUID.randomUUID();
        TransactionDomainEntity tx1 = new TransactionDomainEntity(walletId, BigDecimal.valueOf(50), TransactionTargetType.recharge);
        TransactionDomainEntity tx2 = new TransactionDomainEntity(walletId, BigDecimal.valueOf(100), TransactionTargetType.debit_snack);

        TransactionResponseDto dto1 = new TransactionResponseDto(tx1.getId(), tx1.getId(), tx1.getAmount(), tx1.getTransactionType().name(), "desc1", Instant.now());
        TransactionResponseDto dto2 = new TransactionResponseDto(tx2.getId(), tx2.getId(), tx2.getAmount(), tx2.getTransactionType().name(), "desc2", Instant.now());

        when(listAllTransactionsByWalletIdInputPort.listAllTransactionsByWalletId(walletId))
                .thenReturn(List.of(tx1, tx2));
        when(transactionRestMapper.toResponseDto(tx1)).thenReturn(dto1);
        when(transactionRestMapper.toResponseDto(tx2)).thenReturn(dto2);

        // Act
        ResponseEntity<List<TransactionResponseDto>> response = controller.listAllTransactionsByWalletId(walletId);

        // Assert
        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
        assertEquals(2, response.getBody().size());
        assertEquals(dto1, response.getBody().get(0));
        assertEquals(dto2, response.getBody().get(1));

        verify(listAllTransactionsByWalletIdInputPort, times(1)).listAllTransactionsByWalletId(walletId);
        verify(transactionRestMapper, times(1)).toResponseDto(tx1);
        verify(transactionRestMapper, times(1)).toResponseDto(tx2);
    }

    @Test
    void shouldReturnEmptyListWhenNoTransactions() {
        // Arrange
        UUID walletId = UUID.randomUUID();

        when(listAllTransactionsByWalletIdInputPort.listAllTransactionsByWalletId(walletId))
                .thenReturn(List.of());

        // Act
        ResponseEntity<List<TransactionResponseDto>> response = controller.listAllTransactionsByWalletId(walletId);

        // Assert
        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
        assertTrue(response.getBody().isEmpty());

        verify(listAllTransactionsByWalletIdInputPort, times(1)).listAllTransactionsByWalletId(walletId);
        verifyNoInteractions(transactionRestMapper);
    }
}
