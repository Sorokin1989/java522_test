package com.example.classwork23new.entity.OneToOne;

import jakarta.persistence.*;

@Entity
public class Workstation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String location;

    @OneToOne(mappedBy = "workstation",fetch = FetchType.LAZY)
    private Employee employee;
    //Lazy в момент обращения подгружается из бд с помощью геттера
    // Eager жадная подгрузка подгружает сразу

    // oneToOne -> Eager (по дефолту)
    // manyToOne -> Eager
    // oneToMany -> Lazy
    // manyToMany -> Lazy



}
