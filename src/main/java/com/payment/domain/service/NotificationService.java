package com.payment.domain.service;

import com.payment.domain.data.model.transaction.Transaction;
import com.payment.domain.gateway.NotificationGateway;
import org.slf4j.Logger;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

  private final Logger logger;
  private final NotificationGateway notificationGateway;

  public NotificationService(final Logger logger, final NotificationGateway notificationGateway) {
    this.logger = logger;
    this.notificationGateway = notificationGateway;
  }

  public void sendTransferNotification(final Transaction transaction) {
    try {
      notificationGateway.sendTransferNotification(transaction);
    } catch (final Exception exception) {
      logger.info("Failed to send transfer notification", exception);
    }
  }
}