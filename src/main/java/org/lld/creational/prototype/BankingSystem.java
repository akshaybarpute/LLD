package org.lld.creational.prototype;

public class BankingSystem {
    public static void main(String[] args) {
        // Fetch clones from the pre-configured registry without paying setup overhead
        CorporateAccount account1 = AccountRegistry.getAccountTemplate("GOLD_TEMPLATE");
        account1.setAccountId("ACC-1001");
        account1.setHolderName("Acme Logistics");

        CorporateAccount account2 = AccountRegistry.getAccountTemplate("GOLD_TEMPLATE");
        account2.setAccountId("ACC-1002");
        account2.setHolderName("Global Tech Ltd");

        CorporateAccount account3 = AccountRegistry.getAccountTemplate("PLATINUM_TEMPLATE");
        account3.setAccountId("ACC-9001");
        account3.setHolderName("Enterprise Capital");

        // Display results
        account1.displayAccountInfo();
        account2.displayAccountInfo();
        account3.displayAccountInfo();
    }
}
