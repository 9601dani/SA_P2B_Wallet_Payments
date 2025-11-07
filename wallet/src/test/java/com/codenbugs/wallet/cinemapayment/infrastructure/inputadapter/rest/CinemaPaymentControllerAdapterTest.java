package com.codenbugs.wallet.cinemapayment.infrastructure.inputadapter.rest;

import com.codenbugs.wallet.cinemapayment.application.ports.input.CreatingCinemaPaymentInputPort;
import com.codenbugs.wallet.cinemapayment.application.ports.input.ListAllPaymentsByCinemaIdInputPort;
import com.codenbugs.wallet.cinemapayment.application.usecase.create.CreateCinemaPaymentCaseDto;
import com.codenbugs.wallet.cinemapayment.domain.CinemaPaymentDomainEntity;
import com.codenbugs.wallet.cinemapayment.infrastructure.inputadapter.dto.CinemaPaymentResponseDTo;
import com.codenbugs.wallet.cinemapayment.infrastructure.inputadapter.dto.CreateCinemaPayRequestDto;
import com.codenbugs.wallet.cinemapayment.infrastructure.inputadapter.mapper.CinemaPaymentRestMapper;
import com.codenbugs.wallet.cinemapayment.infrastructure.inputadapter.rest.CinemaPaymentControllerAdapter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class CinemaPaymentControllerAdapterTest {
    @Mock
    private CreatingCinemaPaymentInputPort creatingCinemaPaymentInputPort;

    @Mock
    private ListAllPaymentsByCinemaIdInputPort listAllPaymentsByCinemaIdInputPort;

    @Mock
    private CinemaPaymentRestMapper cinemaPaymentRestMapper;

    @InjectMocks
    private CinemaPaymentControllerAdapter controller;

    private UUID cinemaId;
    private UUID paymentId;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        cinemaId = UUID.randomUUID();
        paymentId = UUID.randomUUID();
    }

    @Test
    void shouldCreateCinemaPayment() {
        // Arrange
        CreateCinemaPayRequestDto requestDto = CreateCinemaPayRequestDto.builder()
                .cinemaId(cinemaId)
                .startDate("2025-11-06")
                .endDate("2025-11-10")
                .build();

        // Act
        var response = controller.createCinemaPayment(requestDto);

        // Assert
        verify(creatingCinemaPaymentInputPort, times(1))
                .createCinemaPayment(any());
        assertEquals(201, response.getStatusCodeValue());
    }

    @Test
    void shouldListAllPaymentsByCinemaId() {
        // Arrange
        CinemaPaymentDomainEntity domainEntity = new CinemaPaymentDomainEntity(
                paymentId,
                cinemaId,
                4,
                LocalDate.of(2025,11,6),
                LocalDate.of(2025,11,10),
                new BigDecimal("50.00")
        );

        List<CinemaPaymentDomainEntity> domainList = List.of(domainEntity);

        CinemaPaymentResponseDTo responseDto = CinemaPaymentResponseDTo.builder()
                .id(paymentId)
                .cinemaId(cinemaId)
                .days(4)
                .startDate(LocalDate.of(2025,11,6))
                .endDate(LocalDate.of(2025,11,10))
                .pricePaid(new BigDecimal("50.00"))
                .build();

        when(listAllPaymentsByCinemaIdInputPort.listAllPaymentsByCinemaId(cinemaId))
                .thenReturn(domainList);

        when(cinemaPaymentRestMapper.toResponseDto(domainEntity))
                .thenReturn(responseDto);

        // Act
        var response = controller.listAllPaymentsByCinemaId(cinemaId);

        // Assert
        verify(listAllPaymentsByCinemaIdInputPort, times(1)).listAllPaymentsByCinemaId(cinemaId);
        verify(cinemaPaymentRestMapper, times(domainList.size())).toResponseDto(domainEntity);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(1, response.getBody().size());
        assertEquals(responseDto, response.getBody().get(0));
    }
}
