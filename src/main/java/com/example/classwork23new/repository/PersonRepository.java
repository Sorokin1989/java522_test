package com.example.classwork23new.repository;


import com.example.classwork23new.entity.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface PersonRepository extends JpaRepository<Person,Long> {

//    Long id(Long id);
}
