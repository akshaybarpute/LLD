package org.lld.structural.proxy;

import java.util.HashMap;
import java.util.Map;

public class CachedVideoProxy implements VideoService{
    private final VideoService realVideoService;
    private final Map<String,String> cache;
    CachedVideoProxy(){
        this.realVideoService=new RealVideoService();
        this.cache=new HashMap<>();
    }
    @Override
    public String getVideoInfo(String videoId) {
        if(cache.get(videoId)!=null){
            return cache.get(videoId);
        }
        String video=this.realVideoService.getVideoInfo(videoId);
        cache.put(videoId,video);
        return video;
    }
}
