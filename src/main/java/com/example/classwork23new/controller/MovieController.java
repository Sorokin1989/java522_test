package com.example.classwork23new.controller;

import com.example.classwork23new.model.MovieApiResponse;
import com.example.classwork23new.services.ForRegistration;
import com.example.classwork23new.services.MovieApiServices;
import org.springframework.beans.factory.ObjectFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


//Bean
//Spring Conteiner - сердце приложения или диспетчер управляющий
//бинами==> Application context IoC
//Dependency Injection (Внедрение зависимости)
//когда объект инжектится внедряется в какую либо ссылку
//(setter,constructor,field)


//как регистрировать класс в контейнере

//@Bean                         --> ставим на объект
//@RestController,@Controller   --> для маршрута
//@Service                      --> для бизнес логики
//@Repository                   --> для бд, работа с бд
//@Configuration                --> конфигурационный класс
//@Component                    --> все остальное


@RestController
@RequestMapping("/api/movie")
public class  MovieController {

    @Autowired
    ObjectFactory<ForRegistration> forRegistration;


    //    @Autowired
//    MovieApiServices movieApiServices;
    MovieApiServices movieApiServices;

    @Autowired
    public MovieController(MovieApiServices movieApiServices) {
        this.movieApiServices = movieApiServices;
    }

//    @Autowired
//    public void setMovieApiServices(MovieApiServices movieApiServices) {
//        this.movieApiServices = movieApiServices;
//    }

    public MovieController() {
    }

    @GetMapping("/search/{title}")
    public ResponseEntity<MovieApiResponse> search(@PathVariable() String title,
                                                   @RequestParam(required = false, defaultValue = "1") Integer page) {
//        forRegistration.getObject().call();
        return movieApiServices.search(title, page);
    }

//    @GetMapping("/search/{title}")
//    public ResponseEntity<String> search(@PathVariable() String title,
//                                         @RequestParam(required = false, defaultValue = "1") Integer page){
//        RestTemplate restTemplate = new RestTemplate();
//        String url = "https://omdbapi.com/?s="+title+"&apikey=12b53682&page="+page;
//
//        ResponseEntity<String> response= restTemplate.exchange(url, HttpMethod.GET,null, String.class);
//
//
//        return response;
//    }


//    @GetMapping("/search")
//    public ResponseEntity<String> search() {
//        RestTemplate restTemplate = new RestTemplate();
//        String url = "https://omdbapi.com/?s=hulk&apikey=12b53682";
//
//      ResponseEntity<String> response= restTemplate.exchange(url, HttpMethod.GET,null, String.class);
//
//        HttpStatusCode statusCode = response.getStatusCode();
//        if(statusCode.is2xxSuccessful()){
//return ResponseEntity.ok(response.getBody());
//        }
//
////        String response=restTemplate.getForObject(url, String.class);
//
//        return response;
//    }


}


