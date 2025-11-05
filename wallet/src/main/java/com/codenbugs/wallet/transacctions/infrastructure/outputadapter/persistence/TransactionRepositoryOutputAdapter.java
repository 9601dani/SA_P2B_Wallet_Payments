package com.codenbugs.wallet.transacctions.infrastructure.outputadapter.persistence;

import com.codenbugs.wallet.common.infrastructure.annotation.PersistenceAdapter;
import com.codenbugs.wallet.transacctions.application.ports.output.CreatingTransactionOutputPort;
import com.codenbugs.wallet.transacctions.application.ports.output.FindingAllTransactionsByWalletIdOutputPort;
import com.codenbugs.wallet.transacctions.domain.models.TransactionDomainEntity;
import com.codenbugs.wallet.transacctions.infrastructure.outputadapter.persistence.entity.TransactionDBEntity;
import com.codenbugs.wallet.transacctions.infrastructure.outputadapter.persistence.mapper.TransactionPersistenceMapper;
import com.codenbugs.wallet.transacctions.infrastructure.outputadapter.persistence.repository.TransactionDBRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@PersistenceAdapter
@RequiredArgsConstructor
public class TransactionRepositoryOutputAdapter implements CreatingTransactionOutputPort, FindingAllTransactionsByWalletIdOutputPort{

    private final TransactionDBRepository transactionDBRepository;
    private final TransactionPersistenceMapper transactionPersistenceMapper;

    @Override
    @Transactional
    public TransactionDomainEntity createTransaction(TransactionDomainEntity domainEntity) {
        TransactionDBEntity dbEntity = transactionPersistenceMapper.toDbEntity(domainEntity);
        var transaction =  transactionDBRepository.save(dbEntity);
        return transactionPersistenceMapper.toDomainEntity(transaction);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TransactionDomainEntity> findAllTransactionsByWalletId(UUID walletId) {
        return transactionDBRepository
                .findAllByWalletId(walletId)
                .stream()
                .map(transactionPersistenceMapper::toDomainEntity)
                .toList();
    }
}
