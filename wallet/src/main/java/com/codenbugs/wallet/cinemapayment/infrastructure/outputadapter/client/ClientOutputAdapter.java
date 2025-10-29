package com.codenbugs.wallet.cinemapayment.infrastructure.outputadapter.client;

import com.codenbugs.wallet.cinemapayment.application.ports.output.FindCinemaByIdOutputPort;
import com.codenbugs.wallet.cinemapayment.infrastructure.outputadapter.client.dto.CinemaResponseDto;
import com.codenbugs.wallet.cinemapayment.infrastructure.outputadapter.client.rest.CinemaResClient;
import com.codenbugs.wallet.common.infrastructure.exception.ExternalServiceException;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ClientOutputAdapter implements FindCinemaByIdOutputPort {

    private final CinemaResClient cinemaResClient;

    @Override
    public CinemaResponseDto findCinemaById(UUID id) {
        try {
            return cinemaResClient.findCinemaById(id);
        }catch (FeignException e) {
            throw new ExternalServiceException("No se pudo obtener el cine para la el cobro.");
        }
    }
}
