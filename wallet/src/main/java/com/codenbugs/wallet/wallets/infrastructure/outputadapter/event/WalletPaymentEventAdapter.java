package com.codenbugs.wallet.wallets.infrastructure.outputadapter.event;

import com.codenbugs.wallet.transacctions.domain.models.TransactionDomainEntity;
import com.codenbugs.wallet.wallets.application.ports.output.WalletPaymentEventPort;
import com.codenbugs.wallet.wallets.domain.model.WalletDomainEntity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.time.ZonedDateTime;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@Component
@RequiredArgsConstructor
public class WalletPaymentEventAdapter implements WalletPaymentEventPort {

    private final RabbitTemplate rabbitTemplate;

    @Value("${rabbitmq.exchange.wallet:wallet.exchange}")
    private String walletExchange;

    @Value("${rabbitmq.routing.wallet_payment_completed:wallet.payment.completed}")
    private String walletPaymentCompletedRoutingKey;

    @Override
    public void publishWalletPaymentCompleted(TransactionDomainEntity transaction, WalletDomainEntity wallet) {
        Map<String, Object> eventMessage = new HashMap<>();
        eventMessage.put("event", "wallet.payment.completed");
        eventMessage.put("timestamp", ZonedDateTime.now().toString());

        Map<String, Object> data = new HashMap<>();
        data.put("transactionId", transaction.getId());
        data.put("walletId", wallet.getId());
        data.put("ownerId", wallet.getOwnerId());
        data.put("amount", transaction.getAmount());
        data.put("transactionType", transaction.getTransactionType().name());
        data.put("description", "Pago por anuncio #AD-" + transaction.getId());

        eventMessage.put("data", data);

        log.info("Publicando evento wallet.payment.completed -> {}", eventMessage);

        rabbitTemplate.convertAndSend(walletExchange, walletPaymentCompletedRoutingKey, eventMessage);
    }
}
