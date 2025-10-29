package com.codenbugs.wallet.cinemapayment.application.ports.output;


import com.codenbugs.wallet.cinemapayment.infrastructure.outputadapter.client.dto.CinemaResponseDto;

import java.util.UUID;

public interface FindCinemaByIdOutputPort {
    CinemaResponseDto findCinemaById(UUID id);
}

