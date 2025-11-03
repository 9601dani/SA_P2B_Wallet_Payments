package com.codenbugs.wallet.wallets.infrastructure.inputadapter.event;

import com.codenbugs.wallet.wallets.application.ports.input.CreatingWalletInputPort;
import com.codenbugs.wallet.wallets.application.usecase.created.CreateWalletCaseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class CreateWalletEventListener {

    private final CreatingWalletInputPort creatingWalletInputPort;

    @RabbitListener(queues = "${rabbitmq.queues.wallet_created_notify}")
    public void handleCreateWallet(Map<String, Object> payload) {

        try {
            CreateWalletCaseDto createWalletCaseDto = new CreateWalletCaseDto(
                    payload.get("ownerType").toString(),
                    UUID.fromString(payload.get("ownerId").toString())
            );
            creatingWalletInputPort.createWallet(createWalletCaseDto);
        }catch (Exception e){
            System.out.println("Error al crear el wallet: " + e.getMessage());
        }

    }
}
