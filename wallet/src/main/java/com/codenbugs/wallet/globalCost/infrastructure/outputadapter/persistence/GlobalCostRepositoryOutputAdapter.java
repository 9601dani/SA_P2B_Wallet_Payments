package com.codenbugs.wallet.globalCost.infrastructure.outputadapter.persistence;

import com.codenbugs.wallet.common.application.exception.EntityNotFount;
import com.codenbugs.wallet.common.infrastructure.annotation.PersistenceAdapter;
import com.codenbugs.wallet.globalCost.application.ports.output.FindingGlobalCostByIdOutputPort;
import com.codenbugs.wallet.globalCost.application.ports.output.FindingGlobalCostOutputPort;
import com.codenbugs.wallet.globalCost.application.ports.output.StoringGlobalCostOutputPort;
import com.codenbugs.wallet.globalCost.application.ports.output.UpdatingGlobalCostOutputPort;
import com.codenbugs.wallet.globalCost.domain.enums.TypeCost;
import com.codenbugs.wallet.globalCost.domain.model.GlobalCostDomainEntity;
import com.codenbugs.wallet.globalCost.infrastructure.inputadapter.mapper.GlobalCostRestMapper;
import com.codenbugs.wallet.globalCost.infrastructure.outputadapter.persistence.entity.GlobalCostDBEntity;
import com.codenbugs.wallet.globalCost.infrastructure.outputadapter.persistence.mapper.GlobalCostMapperPersistence;
import com.codenbugs.wallet.globalCost.infrastructure.outputadapter.persistence.repository.GlobalCostDBRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@PersistenceAdapter
@RequiredArgsConstructor
public class GlobalCostRepositoryOutputAdapter implements FindingGlobalCostOutputPort,
        FindingGlobalCostByIdOutputPort, UpdatingGlobalCostOutputPort, StoringGlobalCostOutputPort
                {

    private final GlobalCostDBRepository globalCostDBRepository;
    private final GlobalCostMapperPersistence globalCostMapperPersistence;

    @Override
    public Optional<GlobalCostDomainEntity> findingGlobalCost(TypeCost typeCost) {
        return globalCostDBRepository.findTopByTypeCostOrderByCreatedAtDesc(typeCost)
                .map(globalCostMapperPersistence::toDomain);
    }

    @Override
    @Transactional
    public GlobalCostDomainEntity saveGlobalCost(GlobalCostDomainEntity globalcost){
        GlobalCostDBEntity globalcostDB = globalCostMapperPersistence.toDbEntity(globalcost);
        GlobalCostDBEntity saveGlogalCost = globalCostDBRepository.save(globalcostDB);
        return globalCostMapperPersistence.toDomain(saveGlogalCost);
    }


    @Override
    @Transactional
    public  GlobalCostDomainEntity update(UUID id, GlobalCostDomainEntity globalCostCinema){
        GlobalCostDBEntity globalCost = globalCostDBRepository.findById(id)
                .orElseThrow(() -> new EntityNotFount("Costos no encontrado con el id: "+id));

        globalCost.setTypeCost(globalCostCinema.getTypeCost());
        globalCost.setCost(globalCostCinema.getCost());
        globalCostDBRepository.save(globalCost);
        return globalCostMapperPersistence.toDomain(globalCost);
    }


    @Override
    @Transactional(readOnly = true)
    public Optional<GlobalCostDomainEntity> findingGlobalCostById(UUID id){
        return globalCostDBRepository.findById(id)
                .map((globalCostMapperPersistence::toDomain));
    }
}
