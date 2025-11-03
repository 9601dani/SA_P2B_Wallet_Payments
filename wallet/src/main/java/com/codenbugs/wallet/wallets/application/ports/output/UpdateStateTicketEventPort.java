package com.codenbugs.wallet.wallets.application.ports.output;

import java.util.UUID;

public interface UpdateStateTicketEventPort {
    void updateStateTicketEvent(String state, UUID ticketId,
                                boolean createEventPayment, UUID walletId);
}
