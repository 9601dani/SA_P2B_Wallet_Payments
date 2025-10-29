package com.codenbugs.wallet.cinemapayment.infrastructure.inputadapter.dto;

import com.codenbugs.wallet.cinemapayment.application.usecase.create.CreateCinemaPaymentCaseDto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.util.UUID;

@Builder(toBuilder = true)
public record CreateCinemaPayRequestDto(
        @NotNull
        UUID cinemaId,
        @NotBlank
        String startDate,
        @NotBlank
        String endDate
) {

    public CreateCinemaPaymentCaseDto toCaseDto() {
        return new CreateCinemaPaymentCaseDto(
                this.cinemaId,
                java.time.LocalDate.parse(this.startDate),
                java.time.LocalDate.parse(this.endDate)
        );
    }
}
