package com.payment.infrastructure.gateway;

import com.payment.domain.gateway.AuthorizationGateway;
import com.payment.infrastructure.integration.authorization.AuthorizationClient;
import feign.FeignException.FeignClientException;
import org.slf4j.Logger;
import org.springframework.stereotype.Component;

@Component
public class AuthorizationGatewayImpl implements AuthorizationGateway {

  private final Logger logger;
  private final AuthorizationClient authorizationClient;

  public AuthorizationGatewayImpl(final Logger logger, final AuthorizationClient authorizationClient) {
    this.logger = logger;
    this.authorizationClient = authorizationClient;
  }

  @Override
  public void authorize() {
    try {
      authorizationClient.authorize();
    } catch (final FeignClientException feignClientException) {
      logger.error("Error authorizing payment", feignClientException);
      throw feignClientException;
    }
  }
}
