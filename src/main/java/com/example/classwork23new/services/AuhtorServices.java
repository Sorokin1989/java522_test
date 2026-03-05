package com.example.classwork23new.services;


import com.example.classwork23new.repository.AuthorRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class AuhtorServices {

    @Autowired
    AuthorRepository authorRepository;

    public void updateAllAuthorsStatus(){

        authorRepository.updateAllAuthorsStatus();
    }
}
