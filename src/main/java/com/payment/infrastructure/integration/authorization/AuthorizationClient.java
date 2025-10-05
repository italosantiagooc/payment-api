package com.payment.infrastructure.integration.authorization;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "authorization-client", url = "${feign.client.authorization.url:https://util.devi.tools/api/v2}")
public interface AuthorizationClient {

  @GetMapping("/authorize")
  void authorize();
}
