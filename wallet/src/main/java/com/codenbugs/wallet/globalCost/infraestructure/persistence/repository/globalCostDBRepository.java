package com.codenbugs.wallet.globalCost.infraestructure.persistence.repository;

import com.codenbugs.wallet.globalCost.infraestructure.persistence.entity.globalCostDBentity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface globalCostDBRepository extends JpaRepository<globalCostDBentity, UUID> {


}
