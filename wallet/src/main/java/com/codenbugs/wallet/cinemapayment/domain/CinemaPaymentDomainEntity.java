package com.codenbugs.wallet.cinemapayment.domain;

import com.codenbugs.wallet.common.application.exception.InvalidPropertyEntityDomain;
import com.codenbugs.wallet.common.domain.annotations.DomainEntity;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@DomainEntity
@Getter
public class CinemaPaymentDomainEntity {
    private UUID id;
    private final UUID cinemaId;
    private Integer days;
    private final LocalDate startDate;
    private final LocalDate endDate;
    private BigDecimal pricePaid;

    public CinemaPaymentDomainEntity(UUID id, UUID cinemaId, Integer days, LocalDate startDate, LocalDate endDate, BigDecimal pricePaid) {
        this.id = id;
        this.cinemaId = cinemaId;
        this.days = days;
        this.startDate = startDate;
        this.endDate = endDate;
        this.pricePaid = pricePaid;
    }

    public CinemaPaymentDomainEntity(UUID cinemaId, LocalDate startDate, LocalDate endDate) {
        this.cinemaId = cinemaId;
        this.startDate = startDate;
        this.endDate = endDate;
        validate();
        this.calculateDurationDays();
    }

    public CinemaPaymentDomainEntity(UUID cinemaId, Integer days, LocalDate startDate, LocalDate endDate, BigDecimal pricePaid) {
        this.cinemaId = cinemaId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.days = days;
        this.pricePaid = pricePaid;
    }

    private void validate(){
        if (startDate.isAfter(endDate)) {
            throw new InvalidPropertyEntityDomain("La fecha de inicio no puede ser mayor que la fecha de finalización.");
        }
    }

    // funcion para calcular la duracion en dias entre startDate y endDate
    public void calculateDurationDays() {
        this.days = (int) (endDate.toEpochDay() - startDate.toEpochDay()) + 1 ;
    }

}
