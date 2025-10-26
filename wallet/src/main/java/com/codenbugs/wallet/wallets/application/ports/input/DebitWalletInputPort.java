package com.codenbugs.wallet.wallets.application.ports.input;

import com.codenbugs.wallet.wallets.application.usecase.debit.DebitWalletCaseDto;

public interface DebitWalletInputPort {
    void debitWallet(DebitWalletCaseDto debitWalletCaseDto);
}
