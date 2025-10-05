package com.payment.domain.service;

import com.payment.domain.data.model.user.User;
import com.payment.domain.exception.UserNotFoundException;
import com.payment.domain.repository.UserRepositoryPort;
import org.springframework.stereotype.Service;

@Service
public class UserService {

  private final UserRepositoryPort userRepositoryPort;

  public UserService(final UserRepositoryPort userRepositoryPort) {
    this.userRepositoryPort = userRepositoryPort;
  }

  public User findById(final Long userId) {
    return userRepositoryPort.findById(userId)
        .orElseThrow(() -> new UserNotFoundException("User not found with id: " + userId));
  }
}