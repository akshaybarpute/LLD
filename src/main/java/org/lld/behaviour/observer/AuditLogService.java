package org.lld.behaviour.observer;

import org.lld.behaviour.strategy.PaymentStrategy;

public class AuditLogService implements PaymentObserver {

    @Override
    public void onPaymentStateChanged(String transactionId,double amount,String status) {
        System.out.printf("[Audit Log] Recorded Txn %s | Status: %s | Amount: $%.2f%n", transactionId, status, amount);    }
}
