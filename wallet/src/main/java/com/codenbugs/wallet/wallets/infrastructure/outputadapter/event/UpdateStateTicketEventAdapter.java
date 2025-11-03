package com.codenbugs.wallet.wallets.infrastructure.outputadapter.event;

import com.codenbugs.wallet.wallets.application.ports.output.UpdateStateTicketEventPort;
import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
public class UpdateStateTicketEventAdapter implements UpdateStateTicketEventPort {

    private final AmqpTemplate amqpTemplate;
    private final String exchange;
    private final String routingKey;


    public UpdateStateTicketEventAdapter(AmqpTemplate amqpTemplate, Environment env) {
        this.amqpTemplate = amqpTemplate;
        this.exchange = env.getProperty("rabbitmq.exchange", "stateTicket.exchange");
        this.routingKey = env.getProperty("rabbitmq.routing.stateTicket_created", "stateTicket.created");
    }

    @Override
    public void updateStateTicketEvent(String state, UUID ticketId, boolean createEventPayment, UUID walletId) {
        try {
            Map<String, Object> payload = new HashMap<>();
            payload.put("state", state);
            payload.put("ticketId", ticketId);
            payload.put("createEventPayment", createEventPayment);
            payload.put("walletId", walletId);
            amqpTemplate.convertAndSend(exchange, routingKey, payload);
        } catch (Exception e) {
            // TODO: manejar el error adecuadamente
        }
    }
}
