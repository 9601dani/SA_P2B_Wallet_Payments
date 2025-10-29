package com.codenbugs.wallet.cinemapayment.application.usecase.list;

import com.codenbugs.wallet.cinemapayment.application.ports.input.ListAllPaymentsByCinemaIdInputPort;
import com.codenbugs.wallet.cinemapayment.application.ports.output.FindingAllPaymentsByCinemaIdOutputPort;
import com.codenbugs.wallet.cinemapayment.domain.CinemaPaymentDomainEntity;
import com.codenbugs.wallet.common.application.annotations.UseCase;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.UUID;

@UseCase
@RequiredArgsConstructor
public class ListAllPaymentsByCinemaIdUseCase implements ListAllPaymentsByCinemaIdInputPort {

    private final FindingAllPaymentsByCinemaIdOutputPort findingAllPaymentsByCinemaIdOutputPort;

    @Override
    public List<CinemaPaymentDomainEntity> listAllPaymentsByCinemaId(UUID cinemaId) {
        return findingAllPaymentsByCinemaIdOutputPort.findAllPaymentsByCinemaId(cinemaId);
    }
}
