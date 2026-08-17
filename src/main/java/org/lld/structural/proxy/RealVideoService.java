package org.lld.structural.proxy;

public class RealVideoService implements VideoService{


    @Override
    public String getVideoInfo(String videoId) {
        System.out.println("Connecting to remote server to fetch metadata for: " + videoId);
        try {
            Thread.sleep(2000);
        }catch (InterruptedException e){
            e.printStackTrace();
        }
        return "Video data for "+videoId;
    }
}
