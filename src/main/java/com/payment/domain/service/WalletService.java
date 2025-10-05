package com.payment.domain.service;

import com.payment.domain.data.model.wallet.Wallet;
import com.payment.domain.exception.WalletNotFoundException;
import com.payment.domain.repository.WalletRepositoryPort;
import org.springframework.stereotype.Service;

@Service
public class WalletService {

  private final WalletRepositoryPort walletRepositoryPort;

  public WalletService(final WalletRepositoryPort walletRepositoryPort) {
    this.walletRepositoryPort = walletRepositoryPort;
  }

  public Wallet findByUserId(final Long userId) {
    return walletRepositoryPort.findByUserId(userId)
        .orElseThrow(() -> new WalletNotFoundException("Wallet not found for user: " + userId));
  }

  public Wallet findByUserIdForTransfer(final Long userId) {
    return walletRepositoryPort.findByUserIdWithLock(userId)
        .orElseThrow(() -> new WalletNotFoundException("Wallet not found for user: " + userId));
  }

  public void save(final Wallet wallet) {
    walletRepositoryPort.save(wallet);
  }
}