package com.codenbugs.wallet.wallets.infrastructure.inputadapter.event;

import com.codenbugs.wallet.wallets.application.ports.input.DebitWalletInputPort;
import com.codenbugs.wallet.wallets.application.ports.output.RevAdEventPort;
import com.codenbugs.wallet.wallets.application.usecase.debit.DebitWalletCaseDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;

@Slf4j
@Component
@RequiredArgsConstructor
public class PayAdEventListener {

    private final DebitWalletInputPort debitWalletInputPort;
    private final RevAdEventPort revAdEventPort;

    @RabbitListener(queues = "${rabbitmq.queues.ad_created_notify}")
    public void handleAdPayment(Map<String, Object> payload) {

        log.info("Mensaje recibido: {}", payload);
        log.info("Claves disponibles: {}", payload.keySet());

        // Validar que walletId no sea null
        Object walletIdObj = payload.get("walletId");
        if (walletIdObj == null) {
            log.error("walletId es null. No se puede procesar el pago. Descartando mensaje.");
            log.error("Payload completo: {}", payload);

            // Intentar enviar evento de rechazo si tenemos el adId
            Object adIdObj = payload.get("adId");
            if (adIdObj != null) {
                try {
                    UUID adId = UUID.fromString(adIdObj.toString());
                    revAdEventPort.revAdEvent("REJECTED", adId, false, null);
                    log.warn("Evento REJECTED enviado para adId: {} (walletId era null)", adId);
                } catch (Exception e) {
                    log.error("Error al enviar evento de rechazo: {}", e.getMessage());
                }
            }
            return;
        }

        try {
            // Crear el DTO con los datos del payload
            DebitWalletCaseDto debitWalletCaseDto = new DebitWalletCaseDto(
                    UUID.fromString(walletIdObj.toString()),
                    new BigDecimal(payload.get("amount").toString()),
                    payload.get("typeTransaction").toString()
            );

            UUID adId = UUID.fromString(payload.get("adId").toString());

            log.info("Procesando pago para walletId: {}, adId: {}, monto: {}",
                    debitWalletCaseDto.getWalletId(), adId, debitWalletCaseDto.getAmount());

            // Intentar debitar la wallet
            debitWalletInputPort.debitWallet(debitWalletCaseDto);

            // Enviar evento de éxito (pago realizado)
            revAdEventPort.revAdEvent("ACTIVE", adId, false, debitWalletCaseDto.getWalletId());

            log.info("Pago procesado exitosamente para adId: {}", adId);

        } catch (Exception e) {
            log.error("Error al debitar la wallet: {}", e.getMessage(), e);

            // Intentar obtener los IDs de forma segura para el evento de rechazo
            try {
                UUID adId = UUID.fromString(payload.get("adId").toString());
                UUID walletId = UUID.fromString(walletIdObj.toString());

                // Enviar evento de rechazo (fondos insuficientes o error)
                revAdEventPort.revAdEvent("REJECTED", adId, false, walletId);

                log.warn("Evento REJECTED enviado para adId: {}, motivo: {}", adId, e.getMessage());
            } catch (Exception ex) {
                log.error("Error al enviar evento de rechazo: {}", ex.getMessage());
            }
        }
    }
}
