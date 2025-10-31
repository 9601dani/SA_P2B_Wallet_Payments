package com.codenbugs.wallet.wallets.application.ports.output;

import java.util.UUID;

public interface RevBlockAdEventPort {
    void revBlockAdEvent(String state, UUID idAdBlock, boolean createEventPayment, UUID walletId);
}
