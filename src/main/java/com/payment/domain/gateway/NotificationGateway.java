package com.payment.domain.gateway;

import com.payment.domain.data.model.transaction.Transaction;

public interface NotificationGateway {

  void sendTransferNotification(Transaction transaction);
}
