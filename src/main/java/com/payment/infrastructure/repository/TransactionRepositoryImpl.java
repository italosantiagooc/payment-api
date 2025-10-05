package com.payment.infrastructure.repository;

import com.payment.domain.data.model.transaction.Transaction;
import com.payment.domain.repository.TransactionRepositoryPort;
import com.payment.infrastructure.data.model.entity.transaction.TransactionEntity;
import com.payment.infrastructure.data.model.entity.user.UserEntity;
import com.payment.infrastructure.persistence.jpa.TransactionJpaRepository;
import org.springframework.stereotype.Component;

@Component
public class TransactionRepositoryImpl implements TransactionRepositoryPort {

  private final TransactionJpaRepository transactionJpaRepository;

  public TransactionRepositoryImpl(final TransactionJpaRepository transactionJpaRepository) {
    this.transactionJpaRepository = transactionJpaRepository;
  }

  @Override
  public void save(final Transaction transaction) {
    final var entity = toEntity(transaction);
    transactionJpaRepository.save(entity);
  }

  private TransactionEntity toEntity(final Transaction domain) {
    final var entity = new TransactionEntity();
    entity.setId(domain.getId());
    entity.setAmount(domain.getAmount().getAmount());
    entity.setTransactionDate(domain.getTransactionDate());
    entity.setStatus(domain.getStatus() != null ? domain.getStatus().name() : null);

    final var payer = new UserEntity();
    payer.setId(domain.getPayerId());
    entity.setPayer(payer);

    final var payee = new UserEntity();
    payee.setId(domain.getPayeeId());
    entity.setPayee(payee);

    return entity;
  }
}
