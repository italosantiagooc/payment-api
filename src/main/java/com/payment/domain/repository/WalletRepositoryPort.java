package com.payment.domain.repository;

import com.payment.domain.data.model.wallet.Wallet;

import java.util.Optional;

public interface WalletRepositoryPort {

  Optional<Wallet> findByUserId(Long userId);

  Optional<Wallet> findByUserIdWithLock(Long userId);

  void save(Wallet wallet);
}