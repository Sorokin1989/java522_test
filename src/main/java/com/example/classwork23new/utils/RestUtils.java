package com.example.classwork23new.utils;

import com.example.classwork23new.model.MovieApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class RestUtils {

@Autowired
Environment env;






//    @Value("${movie.api.base.url}")
//    String baseUrl;
//
//    @Value("${movie.api.key}")
//    String apiKey;
////
////    @Value("${movie.port}")
////    int port;
//
//    @Value("${movie.port}")
//    int[] port;
//
//    @Value("${movie.size:100}")
//    int size;
//
////    @Value("${movie.genres}")
////    String []genres;
//
//    @Value("${movie.genres}")
//    List<String> genres;

    @Autowired
    @Qualifier("restTemplateS")
    RestTemplate restTemplate;

    public MovieApiResponse search(String title, Integer page) {
//
//        for (int p:port){
//        System.out.println(p);
//
//        }
//
//        for (String s:genres){
//            System.out.println(s);
//        }

//        System.out.println(size);
        System.out.println(env.getProperty("movie.size",String.class,"sorokin"));





//        title = title.toLowerCase();
//        MovieApiResponse cacheMovie = cache.getMovie(title);
//        if (cacheMovie != null) {
//            System.out.println("Данные из кэша!");
//            return ResponseEntity.ok(cacheMovie);
//
//
//        }
//        RestTemplate restTemplate = new RestTemplate();
        System.out.println("Send request # " + page);
        String url =env.getProperty("movie.api.base.url")+"?s="+title+"&apikey="+env.getProperty("movie.api.key")+"&page=";
        ResponseEntity<MovieApiResponse> response = restTemplate.exchange(url + page, HttpMethod.GET, null, MovieApiResponse.class);
//String result=response.getBody();
//MovieApiResponse movieApiResponse = response.getBody();
//movieApiResponse.Search.get(0).Title="MMM";
//        return movieApiResponse;
        MovieApiResponse result = new MovieApiResponse();
        if (response.getStatusCode().is2xxSuccessful()) {
            result = response.getBody();


            int totalResult = Integer.parseInt(result.totalResults);
            int pages = (int) Math.ceil(totalResult / 10.0);

            for (int i = 2; i <= pages; i++) {
                System.out.println("Send request # " + i);
                response = restTemplate.exchange(url + i, HttpMethod.GET, null, MovieApiResponse.class);
                if (response.getStatusCode().is2xxSuccessful()) {
                    MovieApiResponse body = response.getBody();
                    result.movies.addAll(body.movies);
                }
            }
//            cache.putMovie(title, result);
//            System.out.println("Сохранилось в кэш!");
        } else {
            return result;
        }
        return result;
    }
}
