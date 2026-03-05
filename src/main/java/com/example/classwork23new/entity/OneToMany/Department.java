package com.example.classwork23new.entity.OneToMany;


import jakarta.persistence.*;

import java.util.Set;

@Entity
public class Department {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @OneToMany(mappedBy = "department")

    Set<Worker> workers;
}
