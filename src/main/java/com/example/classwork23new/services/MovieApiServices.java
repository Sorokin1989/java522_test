package com.example.classwork23new.services;

import com.example.classwork23new.model.MovieApiResponse;
import com.example.classwork23new.utils.RestUtils;
import com.example.classwork23new.utils.SimpleCache;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class MovieApiServices {

    @Autowired
    SimpleCache cache;

    @Autowired
    RestUtils restUtils;

    public ResponseEntity<MovieApiResponse> search(String title, Integer page) {

        title = title.toLowerCase();
        MovieApiResponse cacheMovie = cache.getMovie(title);
        if (cacheMovie != null) {
            System.out.println("Данные из кэша!");
            return ResponseEntity.ok(cacheMovie);


        }
        var result = restUtils.search(title, page);


        cache.putMovie(title, result);
        System.out.println("Сохранилось в кэш!");

        return ResponseEntity.ok(result);
    }

}
