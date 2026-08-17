package org.lld.behaviour.strategy;

public class UpiStrategy implements PaymentStrategy{
    private String upi;
    public UpiStrategy(String upi){
        this.upi=upi;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Amount "+amount+" debited from upi id: "+this.upi);
    }
}
