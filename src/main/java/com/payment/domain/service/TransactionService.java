package com.payment.domain.service;

import com.payment.domain.data.model.transaction.Transaction;
import com.payment.domain.repository.TransactionRepositoryPort;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {

  private final TransactionRepositoryPort transactionRepositoryPort;

  public TransactionService(final TransactionRepositoryPort transactionRepositoryPort) {
    this.transactionRepositoryPort = transactionRepositoryPort;
  }

  public void save(final Transaction transaction) {
    transactionRepositoryPort.save(transaction);
  }
}