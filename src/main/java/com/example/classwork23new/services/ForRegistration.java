package com.example.classwork23new.services;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

@Service
//@Scope("singlton") default
//@Scope("prototype") на каждую ссылку новый объект
//@Scope("request")
// на каждый http запрос новый объект
@Scope("session")// на каждую сессию
//@Scope("application")
//@Scope("websocket")
public class ForRegistration {
    public int id=0;
    public static  int count=0;


    public ForRegistration() {
        this.id = ++count;
        System.out.println("Create instance # " +this.id + "ForRegistration");
    }

    public  void  call(){
        System.out.println("Call method with instance # " +this.id + "ForRegistration");
    }
}
