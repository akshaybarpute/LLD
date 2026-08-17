package org.lld.creational.singleton;

public class Main {

    public static void main(String[] args){
//        DoubleCheckedSingleton instance=DoubleCheckedSingleton.getInstance();
//        System.out.println("Done");
//        instance=DoubleCheckedSingleton.getInstance();

        ThreadSafeSingleton instance =ThreadSafeSingleton.getThreadSafeSingleton();
        System.out.println("done");
    }
}
