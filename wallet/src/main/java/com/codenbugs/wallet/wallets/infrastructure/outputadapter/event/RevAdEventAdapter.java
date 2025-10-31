package com.codenbugs.wallet.wallets.infrastructure.outputadapter.event;

import com.codenbugs.wallet.common.infrastructure.exception.NotificationSendException;
import com.codenbugs.wallet.wallets.application.ports.output.RevAdEventPort;
import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
public class RevAdEventAdapter implements RevAdEventPort {

    private final AmqpTemplate amqpTemplate;
    private final String exchange;
    private final String routingKey;

    public RevAdEventAdapter(AmqpTemplate amqpTemplate, Environment env) {
        this.amqpTemplate = amqpTemplate;
        this.exchange = env.getProperty("rabbitmq.exchange", "revAd.exchange");
        this.routingKey = env.getProperty("rabbitmq.routing.revAd_created", "revAd.created");
    }

    @Override
    public void revAdEvent(String state, UUID idAd, boolean createEventPayment, UUID walletId) {
        try {
            Map<String, Object> payload = new HashMap<>();
            payload.put("state", state);
            payload.put("adId", idAd);
            payload.put("createEventPayment", createEventPayment);
            payload.put("walletId", walletId);

            amqpTemplate.convertAndSend(exchange, routingKey, payload);
        } catch (Exception e) {
            throw new NotificationSendException("Error enviando evento de revisión de Ad: " + e.getMessage());
        }
    }
}
