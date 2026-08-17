package org.lld.creational.factory;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PaymentFactory {

    public static  PaymentProcessor getProcessor(paymentType type){
        if(type==null){
            throw new IllegalArgumentException("paymentType cannot be null");
        }

        if(type.equals(paymentType.UPI)){
            return new UpiProcessor();
        }else if(type.equals(paymentType.CREDIT_CARD)){
            return new CreditCardProcessor();
        }
       return null;
    }
}
