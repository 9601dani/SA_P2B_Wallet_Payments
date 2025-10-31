package com.codenbugs.wallet.wallets.application.ports.output;

import java.util.UUID;

public interface RevAdEventPort {
    void revAdEvent(String state, UUID idAdBlock, boolean createEventPayment, UUID walletId);
}
