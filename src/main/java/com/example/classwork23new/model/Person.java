//package com.example.classwork21.model;
//
//import com.example.classwork21.dto.PersonDto;
//
//public class Person {
//private int id;
//    private String name;
//    private String surname;
//    private int age;
//    private static int count = 1;
//
//    public Person(String name, String surname, int age) {
//    this.id = count++;
//        this.name = name;
//        this.surname = surname;
//        this.age = age;
//    }
//
//    public String getName() {
//        return name;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    public String getSurname() {
//        return surname;
//    }
//
//    public void setSurname(String surname) {
//        this.surname = surname;
//    }
//
//    public int getAge() {
//        return age;
//    }
//
//    public void setAge(int age) {
//        this.age = age;
//    }
//
//    public int getId() {
//        return id;
//    }
//
//    public void setId(int id) {
//        this.id = id;
//    }
//
//    public PersonDto convert( ){
//return new PersonDto(this.name,this.surname,this.age);
//}
//}
