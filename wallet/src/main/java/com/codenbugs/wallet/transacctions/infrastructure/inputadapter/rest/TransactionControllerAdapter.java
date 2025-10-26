package com.codenbugs.wallet.transacctions.infrastructure.inputadapter.rest;

import com.codenbugs.wallet.common.infrastructure.annotation.WebAdapter;
import com.codenbugs.wallet.transacctions.application.ports.input.ListAllTransactionsByWalletIdInputPort;
import com.codenbugs.wallet.transacctions.infrastructure.inputadapter.dto.TransactionResponseDto;
import com.codenbugs.wallet.transacctions.infrastructure.inputadapter.mapper.TransactionRestMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("v1/transactions")
@WebAdapter
@RequiredArgsConstructor
public class TransactionControllerAdapter {

    private final TransactionRestMapper transactionRestMapper;
    private final ListAllTransactionsByWalletIdInputPort listAllTransactionsByWalletIdInputPort;

    @GetMapping("/wallet/{walletId}")
    @Transactional(readOnly = true)
    public ResponseEntity<List<TransactionResponseDto>> listAllTransactionsByWalletId(@PathVariable UUID walletId) {
        List<TransactionResponseDto> transactions = listAllTransactionsByWalletIdInputPort
                .listAllTransactionsByWalletId(walletId)
                .stream()
                .map(transactionRestMapper::toResponseDto)
                .toList();
        return ResponseEntity.ok(transactions);
    }
}
