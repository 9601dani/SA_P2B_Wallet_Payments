package com.codenbugs.wallet.wallets.infrastructure.outputadapter.event;

import com.codenbugs.wallet.common.infrastructure.exception.NotificationSendException;
import com.codenbugs.wallet.wallets.application.ports.output.UpdateStateSnackSaleEventPort;
import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
public class RevSnackSaleEventAdapter implements UpdateStateSnackSaleEventPort {
    private final AmqpTemplate amqpTemplate;
    private final String exchange;
    private final String routingKey;

    public RevSnackSaleEventAdapter(AmqpTemplate amqpTemplate, Environment env) {
        this.amqpTemplate = amqpTemplate;
        this.exchange = env.getProperty("rabbitmq.exchange", "revSnackSale.exchange");
        this.routingKey = env.getProperty("rabbitmq.routing.revSnackSale_created", "revSnackSale.created");
    }

    @Override
    public void UpdateStateSnackSale(String state, UUID snackSaleId, boolean createEventPayment, UUID walletId) {
        try {
            Map<String, Object> payload = new HashMap<>();
            payload.put("state", state);
            payload.put("snackSaleId", snackSaleId);
            payload.put("createEventPayment", createEventPayment);
            payload.put("walletId", walletId);

            amqpTemplate.convertAndSend(exchange, routingKey, payload);
        } catch (Exception e) {
            throw new NotificationSendException("Error enviando evento de revisión de SnackSale: " + e.getMessage());
        }
    }
}
