package com.codenbugs.wallet.transacctions.domain.models;

import com.codenbugs.wallet.common.application.exception.InvalidPropertyEntityDomain;
import com.codenbugs.wallet.common.domain.annotations.DomainEntity;
import com.codenbugs.wallet.transacctions.domain.enums.TransactionTargetType;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@DomainEntity
@Getter
public class TransactionDomainEntity {
    private UUID id;
    private UUID walletId;
    private BigDecimal amount;
    private TransactionTargetType transactionType;
    private String description;
    private Instant transactionDate;

    public TransactionDomainEntity(UUID id, UUID walletId, BigDecimal amount, TransactionTargetType transactionType,
                                   String description, Instant transactionDate) {
        this.id = id;
        this.walletId = walletId;
        this.amount = amount;
        this.transactionType = transactionType;
        this.description = description;
        this.transactionDate = transactionDate;
    }

    // constructor para crear una nueva transacción sin id (se genera automáticamente)
    public TransactionDomainEntity(UUID walletId, BigDecimal amount, TransactionTargetType transactionType) {
        this.walletId = walletId;
        this.amount = amount;
        this.transactionType = transactionType;
        // establecer la fecha de la transacción al momento actual
        this.transactionDate = Instant.now();
        this.validate();
        this.assignDescriptionBasedOnType();
    }

    // validaciones de dominio
    private void validate() {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidPropertyEntityDomain("El monto de la transacción debe ser mayor que cero.");
        }
        if (transactionType == null) {
            throw new InvalidPropertyEntityDomain("El tipo de transacción no puede ser nulo.");
        }
        if (walletId == null) {
            throw new InvalidPropertyEntityDomain("El ID de la billetera no puede ser nulo.");
        }
    }

    // metodo para asignar descripcion en base al transactionType
    public void assignDescriptionBasedOnType() {
        switch (transactionType) {
            case recharge -> this.description = "Recarga realizada a la billetera digital";
            case debit_ticket -> this.description = "Pago de ticket realizado desde la billetera digital";
            case debit_snack -> this.description = "Compra de snack realizada desde la billetera digital";
            case debit_ad -> this.description = "Pago de anuncio realizado desde la billetera digital";
            case debit_ad_block -> this.description = "Pago de bloqueo de anuncio realizado desde la billetera digital";
            case debit_cinema -> this.description = "Pago estancia de cine en el sistema realizado desde la billetera digital";
            default -> this.description = "Transacción realizada desde la billetera digital";
        }
    }



}
