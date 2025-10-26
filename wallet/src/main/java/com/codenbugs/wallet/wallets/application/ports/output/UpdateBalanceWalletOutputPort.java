package com.codenbugs.wallet.wallets.application.ports.output;

import java.math.BigDecimal;
import java.util.UUID;

public interface UpdateBalanceWalletOutputPort {
    void updateBalanceWallet(UUID walletId, BigDecimal newBalance);
}
