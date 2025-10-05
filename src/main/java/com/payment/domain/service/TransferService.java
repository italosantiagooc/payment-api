package com.payment.domain.service;

import com.payment.application.controller.data.model.TransferRequest;
import com.payment.domain.data.model.transaction.Transaction;
import com.payment.domain.data.model.user.User;
import com.payment.domain.data.model.wallet.Wallet;
import com.payment.domain.exception.UnauthorizedTransferException;
import com.payment.domain.valueobject.Money;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

@Service
@Validated
public class TransferService {

  private static final Logger log = LoggerFactory.getLogger(TransferService.class);

  private final UserService userService;
  private final WalletService walletService;
  private final TransactionService transactionService;
  private final AuthorizationService authorizationService;
  private final NotificationService notificationService;

  public TransferService(
      final UserService userService,
      final WalletService walletService,
      final TransactionService transactionService,
      final AuthorizationService authorizationService,
      final NotificationService notificationService) {
    this.userService = userService;
    this.walletService = walletService;
    this.transactionService = transactionService;
    this.authorizationService = authorizationService;
    this.notificationService = notificationService;
  }

  @Transactional(noRollbackFor = UnauthorizedTransferException.class)
  public void transfer(@Valid final TransferRequest request) {
    final User payer = userService.findById(request.getPayer());
    final User payee = userService.findById(request.getPayee());
    final Money amount = Money.of(request.getValue());

    log.info("Starting transfer of {} from user {} to user {}", amount.getAmount(), payer.getId(), payee.getId());

    payer.validateCanTransfer();

    final Wallet payerWallet = walletService.findByUserIdForTransfer(payer.getId());
    final Wallet payeeWallet = walletService.findByUserId(payee.getId());

    payerWallet.validateSufficientBalance(amount);
    payerWallet.debit(amount);
    walletService.save(payerWallet);

    final boolean authorized = authorizationService.authorize();

    if (!authorized) {
      reverseTransfer(payer, payee, amount, payerWallet);
      throw new UnauthorizedTransferException("Transfer not authorized by external service");
    }

    completeTransfer(payer, payee, amount, payeeWallet);
  }

  private void completeTransfer(final User payer, final User payee, final Money amount, final Wallet payeeWallet) {
    log.info("Transfer AUTHORIZED. Completing transaction...");

    payeeWallet.credit(amount);
    walletService.save(payeeWallet);

    final Transaction transaction = Transaction.createTransactionWithSuccess(payer, payee, amount);
    transactionService.save(transaction);

    log.info("Transfer completed successfully. Transaction data: {}", transaction);

    notificationService.sendTransferNotification(transaction);
  }

  private void reverseTransfer(final User payer, final User payee, final Money amount, final Wallet payerWallet) {
    log.error("Transfer NOT AUTHORIZED. Reversing debit...");

    payerWallet.credit(amount);
    walletService.save(payerWallet);

    final Transaction failedTransaction = Transaction.createTransactionWithFailed(payer, payee, amount);
    transactionService.save(failedTransaction);

    log.error("Transfer failed. Transaction ID: {}", failedTransaction.getId());
  }
}