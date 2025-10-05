package com.payment.infrastructure.persistence.jpa;

import com.payment.infrastructure.data.model.entity.wallet.WalletEntity;
import jakarta.persistence.LockModeType;
import jakarta.persistence.QueryHint;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.QueryHints;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface WalletJpaRepository extends JpaRepository<WalletEntity, Long> {

  Optional<WalletEntity> findByUserId(Long userId);

  @Lock(LockModeType.PESSIMISTIC_WRITE)
  @QueryHints({@QueryHint(name = "jakarta.persistence.lock.timeout", value = "10000")})
  @Query("SELECT w FROM WalletEntity w WHERE w.user.id = :userId")
  Optional<WalletEntity> findByUserIdWithLock(@Param("userId") Long userId);
}
