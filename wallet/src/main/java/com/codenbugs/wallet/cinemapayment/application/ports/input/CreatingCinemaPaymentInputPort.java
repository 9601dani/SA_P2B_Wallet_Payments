package com.codenbugs.wallet.cinemapayment.application.ports.input;

import com.codenbugs.wallet.cinemapayment.application.usecase.create.CreateCinemaPaymentCaseDto;

public interface CreatingCinemaPaymentInputPort {
    void createCinemaPayment(CreateCinemaPaymentCaseDto dto);
}
