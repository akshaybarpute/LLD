package org.lld.structural.proxy;

public class Main {
    public static void main(String[] args){
        VideoService service = new CachedVideoProxy();

        // First call: Triggers the expensive network request
        System.out.println(service.getVideoInfo("JVM-Deep-Dive"));
        System.out.println("------------------------------------");

        // Second call: Returns instantly from the proxy's cache
        System.out.println(service.getVideoInfo("JVM-Deep-Dive"));
    }
}
