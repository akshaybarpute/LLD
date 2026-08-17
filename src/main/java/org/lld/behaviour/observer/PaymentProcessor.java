package org.lld.behaviour.observer;

import java.util.ArrayList;
import java.util.List;

public class PaymentProcessor {
    private final List<PaymentObserver> observers=new ArrayList<>();
    public void attach(PaymentObserver observer){
        this.observers.add(observer);
    }
    public void detach(PaymentObserver observer){
        this.observers.remove(observer);
    }

    private void notifyObservers(String transactionId,double amount,String status){
        for(PaymentObserver po:this.observers){
            po.onPaymentStateChanged(transactionId,amount,status);
        }
    }

    public void processPayment(String transactionId,double amount){
        System.out.printf("%n[Core Engine] Processing payment of $%.2f for Txn: %s...%n", amount, transactionId);
        String status="SUCCESS";
        this.notifyObservers(transactionId,amount,status);
    }
}
