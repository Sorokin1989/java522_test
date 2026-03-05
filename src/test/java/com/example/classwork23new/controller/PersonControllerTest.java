package com.example.classwork23new.controller;

import com.example.classwork23new.entity.Author;
import com.example.classwork23new.repository.AuthorRepository;
import com.github.javafaker.Faker;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.List;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc

//@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
//@TestMethodOrder(MethodOrderer.MethodName.class)
//@TestMethodOrder(MethodOrderer.DisplayName.class)
@TestMethodOrder(MethodOrderer.Random.class)
public class PersonControllerTest {
    @Autowired
    AuthorRepository authorRepository;

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private Faker faker;


//    @PostMapping("")
//    public ResponseEntity<Author> create(@RequestBody Author author){
//        Author newAuthor=authorRepository.save(author);
//
//
//        return ResponseEntity.ok().body(newAuthor);
//    }


    @Test
    @Order(1)
    @DisplayName("a")
    public void create_author_valiv_data_return_create_author() throws Exception {
        Author author = new Author();
        author.setName("farid");
        author.setEmail("ddefde@rambler.ru");
        author.setSurname("Abdulaev");
        author.setAge(36);

        mockMvc.perform(
                post("/api/person")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsBytes(author)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name",is(author.getName())))
                .andExpect(jsonPath("$.surname",is(author.getSurname())))
                .andExpect(jsonPath("$.email",is(author.getEmail())))
                .andExpect(jsonPath("$.age",is(author.getAge())));


    }
//        @PostMapping
//        public  ResponseEntity<Author> create(@RequestBody Author author){
//            Author newAuthor=authorRepository.save(author);
//
//
//            return ResponseEntity.ok().body(newAuthor);
//        }

    private void add_1000_author(){
        List<Author>authors=new ArrayList<>();

        if(authorRepository.count()<1000){
            for (int i=0;i<1000;i++){

                Author author=new Author();

                String name=faker.name().name();
                String surname=faker.name().lastName();
                int age=faker.number().numberBetween(0,100);
                String email=faker.internet().emailAddress();

                author.setName(name);
                author.setSurname(surname);
                author.setAge(age);
                author.setEmail(email);

                authors.add(author);





            }

                authorRepository.saveAll(authors);
        }

    }



    @Test
    @Order(3)
    public void get_all_author_return_all_author() throws Exception {

        add_1000_author();

        mockMvc.perform(
                get("/api/person"))
                        .andExpect(status().isOk())
                .andExpect(jsonPath("$",hasSize(greaterThanOrEqualTo(1000))));


    }


    @Test
    @Order(2)
    public void get_all_author_return_not_content() throws Exception {

       authorRepository.deleteAll();


        mockMvc.perform(
                        get("/api/person"))
                .andExpect(status().isNoContent());



    }

    @Test
    @Order(4)
    public void delete_author_existing_id_return_ok() throws Exception {
        Author author = new Author();
        author.setName("farid");
        author.setEmail("ddefde@rambler.ru");
        author.setSurname("Abdulaev");
        author.setAge(36);

        Author saveAuthor=authorRepository.save(author);

        mockMvc.perform(
                        delete("/api/person/{id}",saveAuthor.getId()))

                .andExpect(status().isOk());



    }

    @Test
    @Order(5)
    public void delete_author_non_existing_id_return_notFound() throws Exception {


        mockMvc.perform(
                        delete("/api/person/{id}",-1))

                .andExpect(status().isNotFound());



    }

}
