//package com.example.classwork16.entity.ManyToMany.First;
//
//import jakarta.persistence.*;
//
//import java.util.Set;
//
//@Entity
//public class Student {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    private String name;
//
//    @ManyToMany
//    @JoinTable(
//            name="student_course",
//            joinColumns=@JoinColumn(name ="student_id" ),
//            inverseJoinColumns = @JoinColumn(name = "course_id")
//    )
//    private Set<Course>courses;
//
//
//}
