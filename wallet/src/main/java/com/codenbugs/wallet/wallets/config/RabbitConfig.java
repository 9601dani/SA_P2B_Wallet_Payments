package com.codenbugs.wallet.wallets.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {


    // === WALLET PAYMENT COMPLETED ===
    @Value("${rabbitmq.routing.wallet_payment_completed:wallet.payment.completed}")
    private String walletPaymentCompletedRoutingKey;

    @Value("${rabbitmq.queues.wallet_payment_completed_notify:wallet.payment.completed.queue}")
    private String walletPaymentCompletedQueue;

    @Bean
    public Queue walletPaymentCompletedQueue() {
        return new Queue(walletPaymentCompletedQueue, true);
    }

    @Bean
    public Binding walletPaymentCompletedBinding(Queue walletPaymentCompletedQueue, TopicExchange walletExchange) {
        return BindingBuilder.bind(walletPaymentCompletedQueue)
                .to(walletExchange)
                .with(walletPaymentCompletedRoutingKey);
    }

    // === BLOCK AD ===
    @Value("${rabbitmq.exchange.blockAd:blockAd.exchange}")
    private String blockAdExchange;

    @Value("${rabbitmq.routing.blockAd_created:blockAd.created}")
    private String blockAdCreatedRoutingKey;

    @Value("${rabbitmq.queues.blockAd_created_notify:blockAd.created.queue}")
    private String blockAdCreatedQueue;

    // === REVERT BLOCK AD ===
    @Value("${rabbitmq.exchange.revBlockAd:revBlockAd.exchange}")
    private String revBlockAdExchange;

    @Value("${rabbitmq.routing.revBlockAd_created:revBlockAd.created}")
    private String revBlockAdCreatedRoutingKey;

    @Value("${rabbitmq.queues.revBlockAd_created_notify:revBlockAd.created.queue}")
    private String revBlockAdCreatedQueue;

    // === WALLET ===
    @Value("${rabbitmq.exchange.wallet:wallet.exchange}")
    private String walletExchange;

    @Value("${rabbitmq.routing.wallet_created:wallet.created}")
    private String walletRoutingKey;

    @Value("${rabbitmq.queues.wallet_created_notify:wallet.created.queue}")
    private String walletRegisterQueue;

    // === TICKET ===
    @Value("${rabbitmq.exchange.ticket:ticket.exchange}")
    private String ticketExchange;

    @Value("${rabbitmq.routing.ticket_created:ticket.created}")
    private String ticketCreatedRoutingKey;

    @Value("${rabbitmq.queues.ticket_created_notify:ticket.created.queue}")
    private String ticketCreatedQueue;

    // === STATE TICKET ===
    @Value("${rabbitmq.exchange.stateTicket:stateTicket.exchange}")
    private String stateTicketExchange;

    @Value("${rabbitmq.routing.stateTicket_created:stateTicket.created}")
    private String stateTicketCreatedRoutingKey;

    @Value("${rabbitmq.queues.stateTicket_created_notify:stateTicket.created.queue}")
    private String stateTicketCreatedQueue;

    // === BILL NOTIFICATION ===
    @Value("${rabbitmq.exchange.billTransaction:billTransaction.exchange}")
    private String billTransactionExchange;

    @Value("${rabbitmq.routing.billTransaction_created:billTransaction.created}")
    private String billTransactionCreatedRoutingKey;

    @Value("${rabbitmq.queues.billTransaction_created_notify:billTransaction.created.queue}")
    private String billTransactionCreatedQueue;


    // === BLOCK AD CONFIGURATION ===
    @Bean
    public TopicExchange blockAdExchange() {
        return new TopicExchange(blockAdExchange, true, false);
    }

    @Bean
    public Queue blockAdCreatedQueue() {
        return new Queue(blockAdCreatedQueue, true);
    }

    @Bean
    public Binding blockAdBinding(Queue blockAdCreatedQueue, TopicExchange blockAdExchange) {
        return BindingBuilder.bind(blockAdCreatedQueue)
                .to(blockAdExchange)
                .with(blockAdCreatedRoutingKey);
    }

    // === REVERT BLOCK AD CONFIGURATION ===
    @Bean
    public TopicExchange revBlockAdExchange() {
        return new TopicExchange(revBlockAdExchange, true, false);
    }

    @Bean
    public Queue revBlockAdCreatedQueue() {
        return new Queue(revBlockAdCreatedQueue, true);
    }

    @Bean
    public Binding revBlockAdBinding(Queue revBlockAdCreatedQueue, TopicExchange revBlockAdExchange) {
        return BindingBuilder.bind(revBlockAdCreatedQueue)
                .to(revBlockAdExchange)
                .with(revBlockAdCreatedRoutingKey);
    }

    // === WALLET CONFIGURATION ===
    @Bean
    public TopicExchange walletExchange() {
        return new TopicExchange(walletExchange, true, false);
    }

    @Bean
    public Queue walletQueue() {
        return new Queue(walletRegisterQueue, true);
    }

    @Bean
    public Binding walletBinding(Queue walletQueue, TopicExchange walletExchange) {
        return BindingBuilder.bind(walletQueue)
                .to(walletExchange)
                .with(walletRoutingKey);
    }

    // === TICKET CONFIGURATION ===
    @Bean
    public TopicExchange ticketTopicExchange() {
        return new TopicExchange(ticketExchange, true, false);
    }

    @Bean
    public Queue ticketTopicQueue() {
        return new Queue(ticketCreatedQueue, true);
    }

    @Bean
    public Binding ticketTopicBinding(Queue ticketTopicQueue, TopicExchange ticketTopicExchange) {
        return BindingBuilder.bind(ticketTopicQueue)
                .to(ticketTopicExchange)
                .with(ticketCreatedRoutingKey);
    }

    // === STATE TICKET CONFIGURATION ===
    @Bean
    public TopicExchange stateTicketTopicExchange() {
        return new TopicExchange(stateTicketExchange, true, false);
    }

    @Bean
    public Queue stateTicketTopicQueue() {
        return new Queue(stateTicketCreatedQueue, true);
    }

    @Bean
    public Binding stateTicketTopicBinding(Queue stateTicketTopicQueue, TopicExchange stateTicketTopicExchange) {
        return BindingBuilder.bind(stateTicketTopicQueue)
                .to(stateTicketTopicExchange)
                .with(stateTicketCreatedRoutingKey);
    }

    // === BILL NOTIFICATION CONFIGURATION ===
    @Bean
    public TopicExchange billTransactionTopicExchange() {
        return new TopicExchange(billTransactionExchange, true, false);
    }

    @Bean
    public Queue billTransactionTopicQueue() {
        return new Queue(billTransactionCreatedQueue, true);
    }

    @Bean
    public Binding billTransactionTopicBinding(Queue billTransactionTopicQueue, TopicExchange billTransactionTopicExchange) {
        return BindingBuilder.bind(billTransactionTopicQueue)
                .to(billTransactionTopicExchange)
                .with(billTransactionCreatedRoutingKey);
    }

    // === COMMON ===
    @Bean
    public Jackson2JsonMessageConverter jackson2JsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory,
                                         Jackson2JsonMessageConverter converter) {
        RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);
        rabbitTemplate.setMessageConverter(converter);
        return rabbitTemplate;
    }

    // === AD CREATED ===
    @Value("${rabbitmq.exchange.ad:ad.exchange}")
    private String adExchange;

    @Value("${rabbitmq.routing.ad_created:ad.created}")
    private String adCreatedRoutingKey;

    @Value("${rabbitmq.queues.ad_created_notify:ad.created.queue}")
    private String adCreatedQueue;

    @Bean
    public TopicExchange adExchange() {
        return new TopicExchange(adExchange, true, false);
    }

    @Bean
    public Queue adCreatedQueue() {
        return new Queue(adCreatedQueue, true);
    }

    @Bean
    public Binding adCreatedBinding(Queue adCreatedQueue, TopicExchange adExchange) {
        return BindingBuilder.bind(adCreatedQueue)
                .to(adExchange)
                .with(adCreatedRoutingKey);
    }
}

