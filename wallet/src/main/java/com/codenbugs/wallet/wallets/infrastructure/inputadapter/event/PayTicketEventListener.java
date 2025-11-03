package com.codenbugs.wallet.wallets.infrastructure.inputadapter.event;

import com.codenbugs.wallet.wallets.application.ports.input.DebitWalletInputPort;
import com.codenbugs.wallet.wallets.application.ports.output.UpdateStateTicketEventPort;
import com.codenbugs.wallet.wallets.application.usecase.debit.DebitWalletCaseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;


@Component
@RequiredArgsConstructor
public class PayTicketEventListener {

    private final DebitWalletInputPort debitWalletInputPort;
    private final UpdateStateTicketEventPort updateStateTicketEventPort;

    @RabbitListener(queues = "${rabbitmq.queues.ticket_created_notify}")
    public void handleNewTicket(Map<String, Object> payload) {

        UUID ticketId = null;
        DebitWalletCaseDto debitWalletCaseDto = null;

        try {
            debitWalletCaseDto = new DebitWalletCaseDto(
                    UUID.fromString(payload.get("walletId").toString()),
                    new BigDecimal(payload.get("amount").toString()),
                    payload.get("typeTransaction").toString()
            );

            ticketId = UUID.fromString(payload.get("ticketId").toString());

            debitWalletInputPort.debitWallet(debitWalletCaseDto);
            updateStateTicketEventPort.updateStateTicketEvent("COMPLETED_PAYMENT", ticketId, false, debitWalletCaseDto.getWalletId());
        }catch (Exception e){
            if(ticketId != null || debitWalletCaseDto != null){
                updateStateTicketEventPort.updateStateTicketEvent("REJECTED", ticketId, false, debitWalletCaseDto.getWalletId());
                System.out.println("Error al debitar la wallet: " + e.getMessage());
            }
        }

    }
}
