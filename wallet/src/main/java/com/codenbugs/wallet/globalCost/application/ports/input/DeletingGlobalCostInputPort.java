package com.codenbugs.wallet.globalCost.application.ports.input;

import java.util.UUID;

public interface DeletingGlobalCostInputPort {
    void deleteGlobalCost(UUID id);
}
