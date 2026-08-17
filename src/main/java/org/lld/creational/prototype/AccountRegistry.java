package org.lld.creational.prototype;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AccountRegistry {
    private static final Map<String, CorporateAccount> prototypes = new HashMap<>();

    // Warm up the prototype cache once during application startup
    static {
        CorporateAccount goldAccount = new CorporateAccount(
                "GOLD",
                100_000.00,
                List.of("SWIFT_TRANSFER", "MULTI_CURRENCY", "API_ACCESS")
        );

        CorporateAccount platinumAccount = new CorporateAccount(
                "PLATINUM",
                1_000_000.00,
                List.of("SWIFT_TRANSFER", "MULTI_CURRENCY", "API_ACCESS", "DIRECT_DEBIT", "FX_HEDGING")
        );

        prototypes.put("GOLD_TEMPLATE", goldAccount);
        prototypes.put("PLATINUM_TEMPLATE", platinumAccount);
    }

    public static CorporateAccount getAccountTemplate(String templateType) {
        CorporateAccount prototype = prototypes.get(templateType);
        if (prototype == null) {
            throw new IllegalArgumentException("Unknown account template: " + templateType);
        }
        // Return a fresh clone of the cached prototype
        return (CorporateAccount) prototype.cloneAccount();
    }
}
