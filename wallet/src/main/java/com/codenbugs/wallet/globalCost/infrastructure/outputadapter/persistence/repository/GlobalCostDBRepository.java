package com.codenbugs.wallet.globalCost.infrastructure.outputadapter.persistence.repository;

import com.codenbugs.wallet.globalCost.domain.enums.TypeCost;
import com.codenbugs.wallet.globalCost.infrastructure.outputadapter.persistence.entity.GlobalCostDBEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface GlobalCostDBRepository extends JpaRepository<GlobalCostDBEntity, UUID> {
    Optional<GlobalCostDBEntity> findTopByTypeCostOrderByCreatedAtDesc(TypeCost typeCost);
}
