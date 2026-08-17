package org.lld.behaviour.strategy;

public class CreditCardPaymentStrategy implements PaymentStrategy{
    private String creditCardNum;
    private int cvv;
    private String  expiryDate;
    CreditCardPaymentStrategy(String num,int cvv,String date){
        this.creditCardNum=num;
        this.cvv=cvv;
        this.expiryDate=date;
    }
    @Override
    public void pay(double amount) {
        System.out.println("Amount "+amount+" debited from credit card no. "+this.creditCardNum);
    }
}
