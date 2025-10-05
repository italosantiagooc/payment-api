package com.payment.infrastructure.repository;

import com.payment.domain.data.model.wallet.Wallet;
import com.payment.domain.repository.WalletRepositoryPort;
import com.payment.domain.valueobject.Money;
import com.payment.infrastructure.data.model.entity.user.UserEntity;
import com.payment.infrastructure.data.model.entity.wallet.WalletEntity;
import com.payment.infrastructure.persistence.jpa.WalletJpaRepository;
import java.util.Optional;
import org.springframework.stereotype.Component;

@Component
public class WalletRepositoryImpl implements WalletRepositoryPort {

  private final WalletJpaRepository walletJpaRepository;

  public WalletRepositoryImpl(final WalletJpaRepository walletJpaRepository) {
    this.walletJpaRepository = walletJpaRepository;
  }

  @Override
  public Optional<Wallet> findByUserId(final Long userId) {
    return walletJpaRepository
        .findByUserId(userId)
        .map(this::toDomain);
  }

  @Override
  public Optional<Wallet> findByUserIdWithLock(final Long userId) {
    return walletJpaRepository
        .findByUserIdWithLock(userId)
        .map(this::toDomain);
  }

  @Override
  public void save(final Wallet wallet) {
    final WalletEntity entity = toEntity(wallet);
    walletJpaRepository.save(entity);
  }

  private Wallet toDomain(final WalletEntity entity) {
    return new Wallet(
        entity.getId(),
        entity.getUser().getId(),
        Money.of(entity.getBalance())
    );
  }

  private WalletEntity toEntity(final Wallet domain) {
    final WalletEntity entity = new WalletEntity();
    entity.setId(domain.getId());
    entity.setBalance(domain.getBalance().getAmount());

    if (domain.getUserId() != null) {
      final UserEntity user = new UserEntity();
      user.setId(domain.getUserId());
      entity.setUser(user);
    }

    return entity;
  }
}
