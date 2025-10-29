package com.codenbugs.wallet.cinemapayment.application.ports.output;

import com.codenbugs.wallet.cinemapayment.domain.CinemaPaymentDomainEntity;

public interface StoringCinemaPaymentInputPort {
    void saveCinemaPayment(CinemaPaymentDomainEntity cinemaPayment);
}
