package org.lld.structural.adaptor;

public class PaymentRequest {
    private String userEmail;
    private double amountInINR;
    public PaymentRequest(String userEmail,double amountInINR){
        this.userEmail=userEmail;
        this.amountInINR=amountInINR;
    }
    public String getUserEmail() { return userEmail; }
    public double getAmountInINR() { return amountInINR; }
}
