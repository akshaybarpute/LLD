package org.lld.structural.adaptor;

public class PaypalAPI {
    public void makePayment(String email, double amountInDollars) {
        System.out.println("PayPal: Sending payment of $" + amountInDollars + " to " + email);
    }
}
