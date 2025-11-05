package com.codenbugs.wallet.wallets.application.ports.output;

import java.util.UUID;

public interface UpdateStateSnackSaleEventPort {
    void UpdateStateSnackSale(String state, UUID snackSaleId, boolean createEventPayment, UUID walletId);
}
