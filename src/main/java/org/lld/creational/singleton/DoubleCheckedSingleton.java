package org.lld.creational.singleton;

public class DoubleCheckedSingleton {
    private static volatile DoubleCheckedSingleton instance;

    private DoubleCheckedSingleton(){}

    public static DoubleCheckedSingleton getInstance(){
        DoubleCheckedSingleton result=instance;
        if(result==null){
            synchronized (DoubleCheckedSingleton.class){
                System.out.println("Creating instance");
                result=instance;
                if(result==null){
                    instance=new DoubleCheckedSingleton();
                }
            }
        } else {
            System.out.println("Not creating instance");
        }
        return result;
    }
}
