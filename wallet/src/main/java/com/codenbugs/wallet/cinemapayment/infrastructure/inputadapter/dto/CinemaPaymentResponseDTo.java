package com.codenbugs.wallet.cinemapayment.infrastructure.inputadapter.dto;

import lombok.Builder;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Builder(toBuilder = true)
public record CinemaPaymentResponseDTo(
        UUID id,
        UUID cinemaId,
        Integer days,
        LocalDate startDate,
        LocalDate endDate,
        BigDecimal pricePaid
) {
}
