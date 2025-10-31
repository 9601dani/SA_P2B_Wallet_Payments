package com.codenbugs.wallet.wallets.infrastructure.outputadapter.event;

import com.codenbugs.wallet.common.infrastructure.exception.NotificationSendException;
import com.codenbugs.wallet.wallets.application.ports.output.RevBlockAdEventPort;
import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
public class RevAdBlockEventAdapter implements RevBlockAdEventPort {

    private final AmqpTemplate amqpTemplate;
    private final String exchange;
    private final String routingKey;

    public RevAdBlockEventAdapter(AmqpTemplate amqpTemplate, Environment env) {
        this.amqpTemplate = amqpTemplate;
        this.exchange = env.getProperty("rabbitmq.exchange", "revBlockAd.exchange");
        this.routingKey = env.getProperty("rabbitmq.routing.revBlockAd_created", "revBlockAd.created");
    }


    @Override
    public void revBlockAdEvent(String state, UUID idAdBlock, boolean createEventPayment, UUID walletId) {
        try {
            Map<String, Object> payload = new HashMap<>();
            payload.put("state", state);
            payload.put("adBlockId", idAdBlock);
            payload.put("createEventPayment", createEventPayment);
            payload.put("walletId", walletId);
            amqpTemplate.convertAndSend(exchange, routingKey, payload);
        } catch (Exception e) {
            // TODO: manejar el error adecuadamente
        }
    }
}
