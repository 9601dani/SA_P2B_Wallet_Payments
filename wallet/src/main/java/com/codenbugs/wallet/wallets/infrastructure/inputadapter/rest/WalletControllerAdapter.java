package com.codenbugs.wallet.wallets.infrastructure.inputadapter.rest;

import com.codenbugs.wallet.common.infrastructure.annotation.WebAdapter;
import com.codenbugs.wallet.wallets.application.ports.input.CreatingWalletInputPort;
import com.codenbugs.wallet.wallets.application.ports.input.DebitWalletInputPort;
import com.codenbugs.wallet.wallets.application.ports.input.FindingWalletByOwnerIdInputPort;
import com.codenbugs.wallet.wallets.application.ports.input.RechargeWalletInputPort;
import com.codenbugs.wallet.wallets.domain.model.WalletDomainEntity;
import com.codenbugs.wallet.wallets.infrastructure.inputadapter.dto.CreateWalletRequestDto;
import com.codenbugs.wallet.wallets.infrastructure.inputadapter.dto.DebitRequestDto;
import com.codenbugs.wallet.wallets.infrastructure.inputadapter.dto.RechargeRequestDto;
import com.codenbugs.wallet.wallets.infrastructure.inputadapter.dto.WalletResponseDto;
import com.codenbugs.wallet.wallets.infrastructure.inputadapter.mapper.WalletRestMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("v1/wallets")
@WebAdapter
@RequiredArgsConstructor
public class WalletControllerAdapter {

    private final WalletRestMapper walletRestMapper;
    private final CreatingWalletInputPort creatingWalletInputPort;
    private final FindingWalletByOwnerIdInputPort findingWalletByOwnerIdInputPort;
    private final RechargeWalletInputPort rechargeWalletInputPort;
    private final DebitWalletInputPort debitWalletInputPort;

    @PostMapping
    @Transactional
    public ResponseEntity<Void> createWallet(@RequestBody @Valid CreateWalletRequestDto requestDto) {
        var command = requestDto.toCaseDto();
        creatingWalletInputPort.createWallet(command);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/owner/{ownerId}")
    public ResponseEntity<WalletResponseDto> findWalletByOwnerId(@PathVariable UUID ownerId) {
        WalletDomainEntity domainEntity = findingWalletByOwnerIdInputPort.findWalletByOwnerId(ownerId);
        WalletResponseDto responseDto = walletRestMapper.toResponseDto(domainEntity);
        return ResponseEntity.ok(responseDto);
    }

    @PostMapping("/recharge")
    @Transactional
    public ResponseEntity<Void> rechargeWallet(@RequestBody @Valid RechargeRequestDto requestDto) {
        var command = requestDto.toCaseDto();
        rechargeWalletInputPort.rechargeWallet(command);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/debit")
    @Transactional
    public ResponseEntity<Void> debitWallet(@RequestBody @Valid DebitRequestDto requestDto) {
        var command = requestDto.toCaseDto();
        debitWalletInputPort.debitWallet(command);
        return ResponseEntity.ok().build();
    }

}
