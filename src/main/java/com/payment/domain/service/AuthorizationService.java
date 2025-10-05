package com.payment.domain.service;

import com.payment.domain.gateway.AuthorizationGateway;
import org.springframework.stereotype.Service;

@Service
public class AuthorizationService {

  private final AuthorizationGateway authorizationGateway;

  public AuthorizationService(final AuthorizationGateway authorizationGateway) {
    this.authorizationGateway = authorizationGateway;
  }

  public boolean authorize() {
    try {
      authorizationGateway.authorize();
      return true;
    } catch (final Exception exception) {
      return false;
    }
  }
}