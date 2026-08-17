package org.lld.creational.builder;

public class Main {
    public static void main(String[] args){
        User user= User.builder("Akshay","Barpute")
                .age(32)
                .address("My Address")
                .build();

        System.out.println(user.toString());
    }
}
