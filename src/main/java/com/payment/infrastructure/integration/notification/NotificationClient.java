package com.payment.infrastructure.integration.notification;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(name = "notification-client", url = "${feign.client.notification.url:https://util.devi.tools/api/v1}")
public interface NotificationClient {

  @PostMapping("/notify")
  void sendNotification();
}
