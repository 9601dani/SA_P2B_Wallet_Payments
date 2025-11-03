package com.codenbugs.wallet.wallets.infrastructure.inputadapter.event;

import com.codenbugs.wallet.wallets.application.ports.input.DebitWalletInputPort;
import com.codenbugs.wallet.wallets.application.ports.output.RevBlockAdEventPort;
import com.codenbugs.wallet.wallets.application.usecase.debit.DebitWalletCaseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class PayBlockAdEventListener {

    private final DebitWalletInputPort debitWalletInputPort;
    private final RevBlockAdEventPort revBlockAdEventPort;

    @RabbitListener(queues = "${rabbitmq.queues.blockAd_created_notify}")
    public void handleNewShowTime(Map<String, Object> payload) {

        UUID adBlockId = null;
        DebitWalletCaseDto debitWalletCaseDto = null;

        try {
            debitWalletCaseDto = new DebitWalletCaseDto(
                    UUID.fromString(payload.get("walletId").toString()),
                    new BigDecimal(payload.get("amount").toString()),
                    payload.get("typeTransaction").toString()
            );

            adBlockId = UUID.fromString(payload.get("adBlockId").toString());

            debitWalletInputPort.debitWallet(debitWalletCaseDto);
            revBlockAdEventPort.revBlockAdEvent("ACTIVE", adBlockId, false, debitWalletCaseDto.getWalletId());
        }catch (Exception e){
            if(adBlockId != null || debitWalletCaseDto != null){
                revBlockAdEventPort.revBlockAdEvent("REJECTED", adBlockId, false, debitWalletCaseDto.getWalletId());
                System.out.println("Error al debitar la wallet: " + e.getMessage());
            }
        }

    }
}
