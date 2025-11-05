package com.codenbugs.wallet.wallets.infrastructure.inputadapter.event;

import com.codenbugs.wallet.wallets.application.ports.input.DebitWalletInputPort;
import com.codenbugs.wallet.wallets.application.ports.output.UpdateStateSnackSaleEventPort;
import com.codenbugs.wallet.wallets.application.usecase.debit.DebitWalletCaseDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.amqp.core.Message;

import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;

@Component
@RequiredArgsConstructor
@Slf4j
public class PaySnackSaleEventListener {

    private final DebitWalletInputPort debitWalletInputPort;
    private final UpdateStateSnackSaleEventPort revSnackSaleEventPort;

    @RabbitListener(queues = "${rabbitmq.queues.snack_sale_created_notify}")
    public void handleSnackSalePayment(Map<String, Object> payload) {
        log.info("Payload recibido: {}", payload);
        processMap(payload);
    }

    private void processMap(Map<String, Object> payload) {
        UUID walletId =  UUID.fromString(payload.get("walletId").toString());
        BigDecimal amount = new BigDecimal(payload.get("amount").toString());
        UUID snackSaleId = UUID.fromString(payload.get("snackSaleId").toString());
        boolean createEventPayment = (Boolean) payload.get("createEventPayment");

        log.info("Evento recibido para wallet {}: monto {}", walletId, amount);

        Object walletIdObj = payload.get("walletId");
        if (walletIdObj == null) {
            log.error("walletId es null. No se puede procesar el pago.");

            Object snackSaleIdObj = payload.get("snackSaleId");
            if (snackSaleIdObj != null) {
                try {
                    snackSaleId = UUID.fromString(snackSaleIdObj.toString());
                    revSnackSaleEventPort.UpdateStateSnackSale("REJECTED", snackSaleId, false, null);
                    log.warn("Evento REJECTED enviado para snackSaleId: {} (walletId era null)", snackSaleId);
                } catch (Exception e) {
                    log.error("Error al enviar evento de rechazo: {}", e.getMessage());
                }
            }
            return;
        }

        try {
            DebitWalletCaseDto debitWalletCaseDto = new DebitWalletCaseDto(
                    UUID.fromString(walletIdObj.toString()),
                    new BigDecimal(payload.get("amount").toString()),
                    payload.get("typeTransaction").toString()
            );

            snackSaleId = UUID.fromString(payload.get("snackSaleId").toString());

            log.info("Procesando pago SnackSale -> walletId: {}, snackSaleId: {}, monto: {}",
                    debitWalletCaseDto.getWalletId(), snackSaleId, debitWalletCaseDto.getAmount());

            debitWalletInputPort.debitWallet(debitWalletCaseDto);

            revSnackSaleEventPort.UpdateStateSnackSale("PAID", snackSaleId, false, debitWalletCaseDto.getWalletId());
            log.info("Pago procesado exitosamente para snackSaleId: {}", snackSaleId);

        } catch (Exception e) {
            log.error("Error al debitar la wallet: {}", e.getMessage(), e);

            try {
                snackSaleId = UUID.fromString(payload.get("snackSaleId").toString());
                walletId = UUID.fromString(walletIdObj.toString());
                revSnackSaleEventPort.UpdateStateSnackSale("REJECTED", snackSaleId, false, walletId);
                log.warn("Evento REJECTED enviado para snackSaleId: {}, motivo: {}", snackSaleId, e.getMessage());
            } catch (Exception ex) {
                log.error("Error al enviar evento de rechazo: {}", ex.getMessage());
            }
        }
    }

}
