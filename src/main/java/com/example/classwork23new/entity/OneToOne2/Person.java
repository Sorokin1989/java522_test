//package com.example.classwork21.entity.OneToOne2;
//
//import jakarta.persistence.*;
//
//@Entity
//public class Person {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//    private String username;
//    private String password;
//
//
//    @OneToOne
//    @JoinColumn(name = "profile_id",referencedColumnName = "id",unique = true)
//    private Profile profile;
//}
