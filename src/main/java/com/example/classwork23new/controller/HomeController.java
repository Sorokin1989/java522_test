package com.example.classwork23new.controller;


//MVC
//model - отвечает за содержание классов
//view - визуал
//controller - отбрабатывает запросы





//import com.example.classwork21.dto.PersonDto;
//import com.example.classwork21.dto.PersonDto;
//import com.example.classwork21.dto.PersonDto;
//import com.example.classwork21.dto.PersonDto;
//import com.example.classwork21.dto.PersonDto;






import com.example.classwork23new.entity.Gender;
import com.example.classwork23new.entity.Person;
import com.example.classwork23new.repository.AuthorRepository;
import com.example.classwork23new.repository.PersonRepository;
import com.github.javafaker.Faker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Optional;





@Controller
@RequestMapping("/home")
public class HomeController {

    @Autowired
    PersonRepository personRepository;


    @Autowired
    Faker faker;

    @Autowired
    AuthorRepository authorRepository;

    @GetMapping("/delete/{id}")
    public String deleteById(@PathVariable Long id, Model model) {
        personRepository.deleteById(id);
        return "redirect:/home/hi";
    }

    @DeleteMapping("/delete/{id}")
    public String deleteByIdCorrect(@PathVariable Long id, Model model) {
        personRepository.deleteById(id);
        return "redirect:/home/hi";
    }


    @ResponseBody
    @DeleteMapping("/api/delete/{id}")
    public String deleteByIdAjax(@PathVariable Long id) {
       Optional<Person> result= personRepository.findById(id);
       personRepository.delete(result.get());


        return "Person deleted => " + result.get().toString();
    }

    @GetMapping("/deleteAll")
    public String delete(Model model) {
        personRepository.deleteAll();
        return "pages/home/index";
    }

    @GetMapping("/addAll")
    public String addAll(Model model) {
        boolean isAdd=false;
        if (personRepository.count()==0){
        add_10_person();
        isAdd=true;

        }

        model.addAttribute("status", isAdd);
        return "redirect:/home/hi";
    }


@GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model){
        Optional<Person>result=personRepository.findById(id);

    model.addAttribute("title", "Update Page");
        model.addAttribute("person",result.get());
    String[] genders= Arrays.stream(Gender.values()).map(x->x.name()).toArray(String[]::new);

    model.addAttribute("genders",genders);
        return "pages/home/edit";

    }

    @GetMapping("/add")
    public String add(Model model) {


        model.addAttribute("title", "Create Page");
        model.addAttribute("person", new Person());
       String[] genders= Arrays.stream(Gender.values()).map(x->x.name()).toArray(String[]::new);

        model.addAttribute("genders",genders);


        return "pages/home/create";
    }


    @PostMapping("/create")
    public String create(Model model,Person person) {

        personRepository.save(person);

        return "redirect:/home/hi";
    }


    @GetMapping("/hi")
    public String test(Model model, String sortBy) {

        System.out.println(sortBy);

        model.addAttribute("people", personRepository.findAll());
        return "pages/home/index";
    }


    private void add_10_person() {
        for (int i = 0; i < 10; i++) {

            Person person = new Person();


            String name = faker.name().name();
            String surname = faker.name().lastName();
            int age = faker.number().numberBetween(0, 100);
            Gender gender = Gender.values()[faker.number().numberBetween(0, 2)];
            Boolean isAdmin = faker.number().numberBetween(0, 10) == 5 ? true : false;


            person.setName(name);
            person.setSurname(surname);
            person.setAge(age);
            person.setGender(gender);
            person.setAdmin(isAdmin);


            personRepository.save(person);


        }


    }
}