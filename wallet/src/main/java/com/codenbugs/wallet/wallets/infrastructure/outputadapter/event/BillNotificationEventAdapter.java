package com.codenbugs.wallet.wallets.infrastructure.outputadapter.event;

import com.codenbugs.wallet.transacctions.domain.models.TransactionDomainEntity;
import com.codenbugs.wallet.wallets.application.ports.output.BillNotificationEventPort;
import com.codenbugs.wallet.wallets.domain.model.WalletDomainEntity;
import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class BillNotificationEventAdapter implements BillNotificationEventPort {

    private final AmqpTemplate amqpTemplate;
    private final String exchange;
    private final String routingKey;

    public BillNotificationEventAdapter(AmqpTemplate amqpTemplate, Environment env) {
        this.amqpTemplate = amqpTemplate;
        this.exchange = env.getProperty("rabbitmq.exchange", "billTransaction.exchange");
        this.routingKey = env.getProperty("rabbitmq.routing.billTransaction_created", "billTransaction.created");
    }


    @Override
    public void billNotificationEvent(TransactionDomainEntity transactionDomainEntity, WalletDomainEntity wallet) {
        try {
            Map<String, Object> payload = new HashMap<>();
            payload.put("ownerType", wallet.getOwnerType().name());
            payload.put("ownerId", wallet.getOwnerId());
            payload.put("amount", transactionDomainEntity.getAmount());
            payload.put("transactionType", transactionDomainEntity.getTransactionType().name());
            payload.put("description", transactionDomainEntity.getDescription());
            payload.put("transactionDate", transactionDomainEntity.getTransactionDate().toString());
            amqpTemplate.convertAndSend(exchange, routingKey, payload);
        } catch (Exception e) {
            // TODO: manejar el error adecuadamente
        }
    }
}
