package com.codenbugs.wallet.cinemapayment.application.ports.input;

import com.codenbugs.wallet.cinemapayment.domain.CinemaPaymentDomainEntity;

import java.util.List;
import java.util.UUID;

public interface ListAllPaymentsByCinemaIdInputPort {
    List<CinemaPaymentDomainEntity> listAllPaymentsByCinemaId(UUID cinemaId);
}
