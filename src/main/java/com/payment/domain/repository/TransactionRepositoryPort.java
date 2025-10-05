package com.payment.domain.repository;

import com.payment.domain.data.model.transaction.Transaction;

public interface TransactionRepositoryPort {

  void save(Transaction transaction);
}