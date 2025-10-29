package com.codenbugs.wallet.cinemapayment.application.usecase.create;


import com.codenbugs.wallet.cinemapayment.domain.CinemaPaymentDomainEntity;
import lombok.AllArgsConstructor;
import lombok.Value;

import java.time.LocalDate;
import java.util.UUID;

@Value
@AllArgsConstructor
public class CreateCinemaPaymentCaseDto {
    UUID cinemaId;
    LocalDate startDate;
    LocalDate endDate;

    public CinemaPaymentDomainEntity toDomainEntity() {
        return new CinemaPaymentDomainEntity(
                cinemaId,
                startDate,
                endDate
        );
    }
}
