package com.payment.domain.repository;

import com.payment.domain.data.model.user.User;
import java.util.Optional;

public interface UserRepositoryPort {

  Optional<User> findById(Long userId);
}