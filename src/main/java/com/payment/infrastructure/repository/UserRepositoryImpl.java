package com.payment.infrastructure.repository;

import com.payment.domain.data.model.user.User;
import com.payment.domain.data.model.user.UserType;
import com.payment.domain.repository.UserRepositoryPort;
import com.payment.domain.valueobject.DocumentNumber;
import com.payment.domain.valueobject.Email;
import com.payment.infrastructure.data.model.entity.user.UserEntity;
import com.payment.infrastructure.persistence.jpa.UserJpaRepository;
import java.util.Optional;
import org.springframework.stereotype.Component;

@Component
public class UserRepositoryImpl implements UserRepositoryPort {

  private final UserJpaRepository userJpaRepository;

  public UserRepositoryImpl(final UserJpaRepository userJpaRepository) {
    this.userJpaRepository = userJpaRepository;
  }

  @Override
  public Optional<User> findById(final Long userId) {
    return userJpaRepository
        .findById(userId)
        .map(this::toDomain);
  }

  private User toDomain(final UserEntity entity) {
    final User domain = new User();
    domain.setId(entity.getId());
    domain.setFullName(entity.getFullName());
    domain.setDocument(DocumentNumber.of(entity.getDocument()));
    domain.setEmail(Email.of(entity.getEmail()));
    domain.setPassword(entity.getPassword());
    domain.setUserType(UserType.valueOf(entity.getUserType()));
    return domain;
  }
}