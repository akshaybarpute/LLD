package org.lld.creational.prototype;

import java.util.ArrayList;
import java.util.List;

public class CorporateAccount implements AccountPrototype {
    private String accountId;
    private String holderName;
    private String tier; // e.g., "GOLD", "PLATINUM"
    private double dailyWireLimit;
    private List<String> enabledFeatures; // Expensive matrix to fetch

    // Standard constructor (simulating expensive setup)
    public CorporateAccount(String tier, double dailyWireLimit, List<String> enabledFeatures) {
        this.tier = tier;
        this.dailyWireLimit = dailyWireLimit;
        // In real systems, this might involve DB calls, remote API fetches, etc.
        this.enabledFeatures = new ArrayList<>(enabledFeatures);
    }

    // Copy constructor for cloning (Deep Copy)
    private CorporateAccount(CorporateAccount target) {
        this.tier = target.tier;
        this.dailyWireLimit = target.dailyWireLimit;
        // Deep copying the list so cloned instances have independent feature sets
        this.enabledFeatures = new ArrayList<>(target.enabledFeatures);
    }

    @Override
    public AccountPrototype cloneAccount() {
        return new CorporateAccount(this);
    }

    // Getters and Setters for customization
    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public void setHolderName(String holderName) {
        this.holderName = holderName;
    }

    public void displayAccountInfo() {
        System.out.println("Account [" + accountId + "] | Holder: " + holderName +
                " | Tier: " + tier + " | Limit: $" + dailyWireLimit +
                " | Features: " + enabledFeatures);
    }
}