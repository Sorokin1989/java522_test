package com.example.classwork23new.utils;

import com.example.classwork23new.model.MovieApiResponse;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class SimpleCache {
    Map<String,CacheData> cache=new ConcurrentHashMap<>();
    private long timeToLive;
    public SimpleCache() {

        this.timeToLive = 60 * 1000;
    }

    public void putMovie(String key, MovieApiResponse data) {
        cache.put(key, new CacheData(data));
    }
    public MovieApiResponse getMovie(String key) {
        CacheData cacheData=cache.get(key);
        if(cacheData==null) {
         return null;
        }
        if(cacheData.isExpired()) {
            cache.remove(key);
            return null;
        }
        return cacheData.data;
    }

    public int size(){
        return cache.size();
    }
    public void clear(){
        cache.clear();
    }


    public class CacheData {
        long time;
        MovieApiResponse data;

        public CacheData(MovieApiResponse data) {
            this.data = data;
            this.time = System.currentTimeMillis();
        }

        public  boolean isExpired() {
            return System.currentTimeMillis() - time > timeToLive;
        }
    }

}
