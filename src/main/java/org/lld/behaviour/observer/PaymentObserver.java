package org.lld.behaviour.observer;

public interface PaymentObserver {
    default  void onPaymentStateChanged(String transactionId,double amount,String status){
        System.out.println("Payment Status changed for transaction: "+transactionId);
    }
}
