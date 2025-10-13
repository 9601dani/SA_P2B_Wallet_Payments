package com.codenbugs.wallet.globalCost.infrastructure.inputadapter.rest;

import com.codenbugs.wallet.common.infrastructure.annotation.WebAdapter;
import com.codenbugs.wallet.globalCost.application.ports.input.FindingGlobalCostCinemaInputPort;
import com.codenbugs.wallet.globalCost.domain.model.GlobalCostDomainEntity;
import com.codenbugs.wallet.globalCost.infrastructure.inputadapter.dto.GlobalCostCinemaResponseDto;
import com.codenbugs.wallet.globalCost.infrastructure.inputadapter.mapper.GlobalCostRestMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("v1/global-configs")
@WebAdapter
@RequiredArgsConstructor
public class GlobalCostControllerAdapter {

    private final GlobalCostRestMapper mapper;
    private final FindingGlobalCostCinemaInputPort findingGlobalCostCinemaInputPort;

    @GetMapping("/cinema/cost-per-day")
    public ResponseEntity<GlobalCostCinemaResponseDto> getGlobalCostPerDayCinema() {
        GlobalCostDomainEntity domainEntity = findingGlobalCostCinemaInputPort.findingGlobalCost();
        return ResponseEntity.ok(mapper.toResponseDto(domainEntity));
    }

}
