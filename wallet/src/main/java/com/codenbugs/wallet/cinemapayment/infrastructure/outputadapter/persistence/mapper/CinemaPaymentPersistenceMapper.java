package com.codenbugs.wallet.cinemapayment.infrastructure.outputadapter.persistence.mapper;

import com.codenbugs.wallet.cinemapayment.domain.CinemaPaymentDomainEntity;
import com.codenbugs.wallet.cinemapayment.infrastructure.outputadapter.persistence.entity.CinemaPaymentDBEntity;
import org.springframework.stereotype.Component;

@Component
public class CinemaPaymentPersistenceMapper {

    public CinemaPaymentDBEntity toDBEntity(CinemaPaymentDomainEntity domainEntity) {
        if (domainEntity == null) {
            return null;
        }

        return CinemaPaymentDBEntity.builder()
                .cinemaId(domainEntity.getCinemaId())
                .days(domainEntity.getDays())
                .startDate(domainEntity.getStartDate())
                .endDate(domainEntity.getEndDate())
                .pricePaid(domainEntity.getPricePaid())
                .build();
    }

    public CinemaPaymentDomainEntity toDomainEntity(CinemaPaymentDBEntity dbEntity) {
        if (dbEntity == null) {
            return null;
        }

        return new CinemaPaymentDomainEntity(
                dbEntity.getId(),
                dbEntity.getCinemaId(),
                dbEntity.getDays(),
                dbEntity.getStartDate(),
                dbEntity.getEndDate(),
                dbEntity.getPricePaid()
        );
    }
}
