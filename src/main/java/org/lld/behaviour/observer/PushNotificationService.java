package org.lld.behaviour.observer;

public class PushNotificationService implements PaymentObserver{

    @Override
    public void onPaymentStateChanged(String transactionId,double amount,String status) {
        System.out.println("Payment status changed for transaction: "+transactionId+" of amount: "+amount+" with status: "+status);
    }
}
