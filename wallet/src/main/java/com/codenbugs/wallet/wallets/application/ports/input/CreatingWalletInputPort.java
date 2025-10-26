package com.codenbugs.wallet.wallets.application.ports.input;

import com.codenbugs.wallet.wallets.application.usecase.created.CreateWalletCaseDto;

public interface CreatingWalletInputPort {
    void createWallet(CreateWalletCaseDto command);
}
