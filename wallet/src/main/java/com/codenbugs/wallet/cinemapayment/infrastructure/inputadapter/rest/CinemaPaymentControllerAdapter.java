package com.codenbugs.wallet.cinemapayment.infrastructure.inputadapter.rest;

import com.codenbugs.wallet.cinemapayment.application.ports.input.CreatingCinemaPaymentInputPort;
import com.codenbugs.wallet.cinemapayment.application.ports.input.ListAllPaymentsByCinemaIdInputPort;
import com.codenbugs.wallet.cinemapayment.application.usecase.create.CreateCinemaPaymentCaseDto;
import com.codenbugs.wallet.cinemapayment.infrastructure.inputadapter.dto.CinemaPaymentResponseDTo;
import com.codenbugs.wallet.cinemapayment.infrastructure.inputadapter.dto.CreateCinemaPayRequestDto;
import com.codenbugs.wallet.cinemapayment.infrastructure.inputadapter.mapper.CinemaPaymentRestMapper;
import com.codenbugs.wallet.common.infrastructure.annotation.WebAdapter;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("v1/cinema-payments")
@WebAdapter
@RequiredArgsConstructor
public class CinemaPaymentControllerAdapter {

    private final CreatingCinemaPaymentInputPort creatingCinemaPaymentInputPort;
    private final ListAllPaymentsByCinemaIdInputPort listAllPaymentsByCinemaIdInputPort;
    private final CinemaPaymentRestMapper cinemaPaymentRestMapper;

    @PostMapping
    @Transactional
    public ResponseEntity<Void> createCinemaPayment(@RequestBody @Valid CreateCinemaPayRequestDto requestDto) {
        CreateCinemaPaymentCaseDto caseDto = requestDto.toCaseDto();
        creatingCinemaPaymentInputPort.createCinemaPayment(caseDto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/cinema/{cinemaId}" )
    public ResponseEntity<List<CinemaPaymentResponseDTo>> listAllPaymentsByCinemaId(@PathVariable UUID cinemaId) {
        var payments = listAllPaymentsByCinemaIdInputPort.listAllPaymentsByCinemaId(cinemaId)
                .stream()
                .map(cinemaPaymentRestMapper::toResponseDto)
                .toList();
        return ResponseEntity.ok(payments);
    }


}
