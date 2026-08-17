package org.lld.creational.singleton;

public class ThreadSafeSingleton {

    private ThreadSafeSingleton(){
        if(Holder.instance!=null){
            throw new IllegalMonitorStateException("Instance already created");
        }
    }
    private static class Holder{
        private static final ThreadSafeSingleton instance=new ThreadSafeSingleton();
    }

    public static ThreadSafeSingleton getThreadSafeSingleton(){
        return Holder.instance;
    }
}
