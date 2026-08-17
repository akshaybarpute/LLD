package org.lld.structural.adaptor;

public class Main {
    public static void main(String[] args){
        StripeAPI stripeAPI=new StripeAPI();
        StripeAdaptor stripeAdaptor=new StripeAdaptor(stripeAPI);
        CheckOutService checkOutService=new CheckOutService(stripeAdaptor);
        checkOutService.checkOut(new PaymentRequest("aksh@b.com",20.34));
    }
}
