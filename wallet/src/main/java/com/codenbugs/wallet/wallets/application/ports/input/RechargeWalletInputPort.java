package com.codenbugs.wallet.wallets.application.ports.input;

import com.codenbugs.wallet.wallets.application.usecase.recharge.RechargeWalletCaseDto;

public interface RechargeWalletInputPort {
    void rechargeWallet(RechargeWalletCaseDto dto);
}
