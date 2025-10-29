package com.codenbugs.wallet.cinemapayment.infrastructure.inputadapter.mapper;

import com.codenbugs.wallet.cinemapayment.domain.CinemaPaymentDomainEntity;
import com.codenbugs.wallet.cinemapayment.infrastructure.inputadapter.dto.CinemaPaymentResponseDTo;
import org.springframework.stereotype.Component;

@Component
public class CinemaPaymentRestMapper {

    public CinemaPaymentResponseDTo toResponseDto(CinemaPaymentDomainEntity domainEntity) {
        return CinemaPaymentResponseDTo.builder()
                .id(domainEntity.getId())
                .cinemaId(domainEntity.getCinemaId())
                .days(domainEntity.getDays())
                .startDate(domainEntity.getStartDate())
                .endDate(domainEntity.getEndDate())
                .pricePaid(domainEntity.getPricePaid())
                .build();
    }
}
