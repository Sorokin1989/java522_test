package com.example.classwork23new.controller;

import com.example.classwork23new.entity.Author;
import com.example.classwork23new.repository.AuthorRepository;
import com.example.classwork23new.services.AuhtorServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


//зачем нужны статусы
//1) стандарт
//2) автоматическая обработка
//3) api дизайн

//информационные   100-199
//успешно          200-299
//redirectoin      300-399  перенаправление
//client errors    400-499
//server erroes    500-599

@RestController
@RequestMapping("/api/person")
public class PersonController {


    @Autowired
    AuthorRepository authorRepository;


    @Autowired
    AuhtorServices auhtorServices;



@GetMapping
    public  ResponseEntity<List<Author>> getAll2(){
       List<Author> list= authorRepository.findAll();

       if (list!=null && !list.isEmpty()){
           return ResponseEntity.ok().body(list);
       }
//       return ResponseEntity.notFound().build();
       return ResponseEntity.noContent().build();
    }

    @PostMapping
    public  ResponseEntity<Author> create(@RequestBody Author author){
       Author newAuthor=authorRepository.save(author);


            return ResponseEntity.ok().body(newAuthor);
    }

    @GetMapping("/{id}")
    public  ResponseEntity<Author> getById(@PathVariable Long id){
        return authorRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());

    }

    @PutMapping("/{id}")
    public  ResponseEntity<Author> update(@PathVariable Long id,@RequestBody Author author){
        return authorRepository.findById(id)
                .map(exist->{
                    exist.setName(author.getName());
                    exist.setSurname(author.getSurname());
                    exist.setAge(author.getAge());
                    exist.setEmail(author.getEmail());

                    return ResponseEntity.ok().body(exist);
                })
                .orElse(ResponseEntity.notFound().build());

    }

    @DeleteMapping("/{id}")
    public  ResponseEntity<Void> deleteById(@PathVariable Long id){
        return authorRepository.findById(id)
                .map(author -> {
                    authorRepository.delete(author);
                    return ResponseEntity.ok().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());

    }


}
