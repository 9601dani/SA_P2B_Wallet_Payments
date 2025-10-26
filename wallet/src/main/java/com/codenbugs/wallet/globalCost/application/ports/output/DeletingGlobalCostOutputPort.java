package com.codenbugs.wallet.globalCost.application.ports.output;

import java.util.UUID;

public interface DeletingGlobalCostOutputPort {
    void deleteGlobalCost(UUID id);
}
