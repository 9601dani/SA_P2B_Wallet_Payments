package com.codenbugs.wallet.globalCost.infrastructure.inputadapter.rest;

import com.codenbugs.wallet.common.infrastructure.annotation.WebAdapter;
import com.codenbugs.wallet.globalCost.application.ports.input.*;
import com.codenbugs.wallet.globalCost.application.usecase.createglobalcost.CreateGlobalCostDto;
import com.codenbugs.wallet.globalCost.application.usecase.updateglobalcost.UpdateGlobalCostDto;
import com.codenbugs.wallet.globalCost.domain.model.GlobalCostDomainEntity;
import com.codenbugs.wallet.globalCost.infrastructure.inputadapter.dto.GlobalCostCinemaResponseDto;
import com.codenbugs.wallet.globalCost.infrastructure.inputadapter.dto.GlobalCostCinemaResquestDto;
import com.codenbugs.wallet.globalCost.infrastructure.inputadapter.mapper.GlobalCostRestMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("v1/global-configs")
@WebAdapter
@RequiredArgsConstructor
public class GlobalCostControllerAdapter {

    private final GlobalCostRestMapper mapper;
    private final FindingGlobalCostCinemaInputPort findingGlobalCostCinemaInputPort;
    private final FindingGlobalCostAdsInputPort findingGlobalCostAdsInputPort;
    private final FindingGlobalCostByIdInputPort findingGlobalCostByIdInputPort;
    private final CreatingGlobalCostInputPort creatingGlobalCostInputPort;
    private final UpdatingGlobalCostInputPort updatingGlobalCostInputPort;

    @GetMapping("/cinema/cost-per-day")
    public ResponseEntity<GlobalCostCinemaResponseDto> getGlobalCostPerDayCinema() {
        GlobalCostDomainEntity domainEntity = findingGlobalCostCinemaInputPort.findingGlobalCost();
        return ResponseEntity.ok(mapper.toResponseDto(domainEntity));
    }

    @GetMapping("/ads/cost-per-day")
    public ResponseEntity<GlobalCostCinemaResponseDto> getGlobalCostPerDayAds() {
        GlobalCostDomainEntity domainEntity = findingGlobalCostAdsInputPort.findingGlobalCost();
        return ResponseEntity.ok(mapper.toResponseDto(domainEntity));
    }

    @PostMapping
    @Transactional
    public ResponseEntity<GlobalCostCinemaResponseDto> createCost(@RequestBody @Valid GlobalCostCinemaResquestDto globalCostCinemaResquestDto){
        CreateGlobalCostDto costDto = globalCostCinemaResquestDto.toDomain();
        GlobalCostDomainEntity costDomain = creatingGlobalCostInputPort.createGlobalCost(costDto);

        GlobalCostCinemaResponseDto globalcostResponseDto = mapper.toResponseDto(costDomain);
        return ResponseEntity.status(HttpStatus.CREATED).body(globalcostResponseDto);

    }

    @PutMapping("{id}")
    public ResponseEntity<GlobalCostCinemaResponseDto> updateCinema(@PathVariable UUID id, @RequestBody @Valid GlobalCostCinemaResquestDto globalCostCinemaResquestDto){

        UpdateGlobalCostDto updateCinemaDto = globalCostCinemaResquestDto.toUpdateDomain();
        GlobalCostDomainEntity domain = updatingGlobalCostInputPort.updateGlobalCost(id, updateCinemaDto);

        GlobalCostCinemaResponseDto cinemaResponseDto = mapper.toResponseDto(domain);
        return ResponseEntity.status(HttpStatus.CREATED).body(cinemaResponseDto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<GlobalCostCinemaResponseDto> findGlobalById(@PathVariable UUID id){
        GlobalCostCinemaResponseDto globalCostCinemaResponseDto = mapper.toResponseDto(findingGlobalCostByIdInputPort.findingGlobalCostById(id));
        return ResponseEntity.ok(globalCostCinemaResponseDto);
    }
}
