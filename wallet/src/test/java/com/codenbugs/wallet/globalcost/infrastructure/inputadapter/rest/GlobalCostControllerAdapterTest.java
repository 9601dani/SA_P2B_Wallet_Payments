package com.codenbugs.wallet.globalcost.infrastructure.inputadapter.rest;

import com.codenbugs.wallet.globalCost.application.ports.input.*;
import com.codenbugs.wallet.globalCost.application.usecase.createglobalcost.CreateGlobalCostDto;
import com.codenbugs.wallet.globalCost.application.usecase.updateglobalcost.UpdateGlobalCostDto;
import com.codenbugs.wallet.globalCost.domain.model.GlobalCostDomainEntity;
import com.codenbugs.wallet.globalCost.infrastructure.inputadapter.dto.GlobalCostCinemaResponseDto;
import com.codenbugs.wallet.globalCost.infrastructure.inputadapter.dto.GlobalCostCinemaResquestDto;
import com.codenbugs.wallet.globalCost.infrastructure.inputadapter.mapper.GlobalCostRestMapper;
import com.codenbugs.wallet.globalCost.infrastructure.inputadapter.rest.GlobalCostControllerAdapter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.math.BigDecimal;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class GlobalCostControllerAdapterTest {
    @Mock
    private GlobalCostRestMapper mapper;
    @Mock
    private FindingGlobalCostCinemaInputPort findingGlobalCostCinemaInputPort;
    @Mock
    private FindingGlobalCostAdsInputPort findingGlobalCostAdsInputPort;
    @Mock
    private FindingGlobalCostByIdInputPort findingGlobalCostByIdInputPort;
    @Mock
    private CreatingGlobalCostInputPort creatingGlobalCostInputPort;
    @Mock
    private UpdatingGlobalCostInputPort updatingGlobalCostInputPort;

    private GlobalCostControllerAdapter controller;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        controller = new GlobalCostControllerAdapter(
                mapper,
                findingGlobalCostCinemaInputPort,
                findingGlobalCostAdsInputPort,
                findingGlobalCostByIdInputPort,
                creatingGlobalCostInputPort,
                updatingGlobalCostInputPort
        );
    }

    @Test
    void shouldReturnCinemaGlobalCost() {
        UUID id = UUID.randomUUID();
        GlobalCostDomainEntity domain = new GlobalCostDomainEntity(id, null, BigDecimal.valueOf(100));
        GlobalCostCinemaResponseDto responseDto = GlobalCostCinemaResponseDto.builder().id(id).cost(BigDecimal.valueOf(100)).build();

        when(findingGlobalCostCinemaInputPort.findingGlobalCost()).thenReturn(domain);
        when(mapper.toResponseDto(domain)).thenReturn(responseDto);

        ResponseEntity<GlobalCostCinemaResponseDto> response = controller.getGlobalCostPerDayCinema();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(responseDto, response.getBody());
        verify(findingGlobalCostCinemaInputPort, times(1)).findingGlobalCost();
        verify(mapper, times(1)).toResponseDto(domain);
    }

    @Test
    void shouldReturnAdsGlobalCost() {
        UUID id = UUID.randomUUID();
        GlobalCostDomainEntity domain = new GlobalCostDomainEntity(id, null, BigDecimal.valueOf(50));
        GlobalCostCinemaResponseDto responseDto = GlobalCostCinemaResponseDto.builder().id(id).cost(BigDecimal.valueOf(50)).build();

        when(findingGlobalCostAdsInputPort.findingGlobalCost()).thenReturn(domain);
        when(mapper.toResponseDto(domain)).thenReturn(responseDto);

        ResponseEntity<GlobalCostCinemaResponseDto> response = controller.getGlobalCostPerDayAds();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(responseDto, response.getBody());
        verify(findingGlobalCostAdsInputPort, times(1)).findingGlobalCost();
        verify(mapper, times(1)).toResponseDto(domain);
    }

    @Test
    void shouldCreateGlobalCost() {
        UUID id = UUID.randomUUID();
        GlobalCostCinemaResquestDto requestDto = new GlobalCostCinemaResquestDto(null, BigDecimal.valueOf(120));
        CreateGlobalCostDto createDto = requestDto.toDomain();
        GlobalCostDomainEntity savedDomain = new GlobalCostDomainEntity(id, null, BigDecimal.valueOf(120));
        GlobalCostCinemaResponseDto responseDto = GlobalCostCinemaResponseDto.builder().id(id).cost(BigDecimal.valueOf(120)).build();

        when(creatingGlobalCostInputPort.createGlobalCost(createDto)).thenReturn(savedDomain);
        when(mapper.toResponseDto(savedDomain)).thenReturn(responseDto);

        ResponseEntity<GlobalCostCinemaResponseDto> response = controller.createCost(requestDto);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(responseDto, response.getBody());
        verify(creatingGlobalCostInputPort, times(1)).createGlobalCost(createDto);
        verify(mapper, times(1)).toResponseDto(savedDomain);
    }

    @Test
    void shouldUpdateGlobalCost() {
        UUID id = UUID.randomUUID();
        GlobalCostCinemaResquestDto requestDto = new GlobalCostCinemaResquestDto(null, BigDecimal.valueOf(150));
        UpdateGlobalCostDto updateDto = requestDto.toUpdateDomain();
        GlobalCostDomainEntity updatedDomain = new GlobalCostDomainEntity(id, null, BigDecimal.valueOf(150));
        GlobalCostCinemaResponseDto responseDto = GlobalCostCinemaResponseDto.builder().id(id).cost(BigDecimal.valueOf(150)).build();

        when(updatingGlobalCostInputPort.updateGlobalCost(id, updateDto)).thenReturn(updatedDomain);
        when(mapper.toResponseDto(updatedDomain)).thenReturn(responseDto);

        ResponseEntity<GlobalCostCinemaResponseDto> response = controller.updateCinema(id, requestDto);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(responseDto, response.getBody());
        verify(updatingGlobalCostInputPort, times(1)).updateGlobalCost(id, updateDto);
        verify(mapper, times(1)).toResponseDto(updatedDomain);
    }

    @Test
    void shouldFindGlobalCostById() {
        UUID id = UUID.randomUUID();
        GlobalCostDomainEntity domain = new GlobalCostDomainEntity(id, null, BigDecimal.valueOf(80));
        GlobalCostCinemaResponseDto responseDto = GlobalCostCinemaResponseDto.builder().id(id).cost(BigDecimal.valueOf(80)).build();

        when(findingGlobalCostByIdInputPort.findingGlobalCostById(id)).thenReturn(domain);
        when(mapper.toResponseDto(domain)).thenReturn(responseDto);

        ResponseEntity<GlobalCostCinemaResponseDto> response = controller.findGlobalById(id);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(responseDto, response.getBody());
        verify(findingGlobalCostByIdInputPort, times(1)).findingGlobalCostById(id);
        verify(mapper, times(1)).toResponseDto(domain);
    }
}
