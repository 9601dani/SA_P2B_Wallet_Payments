package com.codenbugs.wallet.cinemapayment.application.ports.output;

import com.codenbugs.wallet.cinemapayment.domain.CinemaPaymentDomainEntity;

import java.util.List;
import java.util.UUID;

public interface FindingAllPaymentsByCinemaIdOutputPort {
    List<CinemaPaymentDomainEntity> findAllPaymentsByCinemaId(UUID cinemaId);
}
