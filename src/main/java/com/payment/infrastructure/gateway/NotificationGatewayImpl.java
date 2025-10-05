package com.payment.infrastructure.gateway;

import com.payment.domain.data.model.transaction.Transaction;
import com.payment.domain.gateway.NotificationGateway;
import com.payment.infrastructure.integration.notification.NotificationClient;
import feign.FeignException.FeignClientException;
import org.slf4j.Logger;
import org.springframework.stereotype.Component;

@Component
public class NotificationGatewayImpl implements NotificationGateway {

  private final Logger logger;
  private final NotificationClient notificationClient;

  public NotificationGatewayImpl(final Logger logger, final NotificationClient notificationClient) {
    this.logger = logger;
    this.notificationClient = notificationClient;
  }

  @Override
  public void sendTransferNotification(final Transaction transaction) {
    try {
      notificationClient.sendNotification();
      logger.info("Notification sent successfully for transaction: {}", transaction.getId());
    } catch (final FeignClientException feignClientException) {
      logger.error("Error authorizing payment", feignClientException);
      throw feignClientException;
    }
  }
}
