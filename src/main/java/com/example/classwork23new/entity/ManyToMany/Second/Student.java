package com.example.classwork23new.entity.ManyToMany.Second;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @OneToMany(mappedBy = "student")
private List<StudentCourse> studentCourses;


}
