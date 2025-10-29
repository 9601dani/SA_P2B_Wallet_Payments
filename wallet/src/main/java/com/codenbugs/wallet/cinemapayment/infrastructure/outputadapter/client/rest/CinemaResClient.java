package com.codenbugs.wallet.cinemapayment.infrastructure.outputadapter.client.rest;

import com.codenbugs.wallet.cinemapayment.infrastructure.outputadapter.client.dto.CinemaResponseDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.UUID;

@FeignClient(name = "cinema", url = "${client.services.cinema}/api/cinema")
public interface CinemaResClient {

    @GetMapping("/v1/cinemas/{id}")
    CinemaResponseDto findCinemaById(@PathVariable UUID id);
}

