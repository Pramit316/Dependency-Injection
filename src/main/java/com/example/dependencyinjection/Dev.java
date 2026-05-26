package com.example.dependencyinjection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;

@Component
public class Dev {

    @Autowired //this creates a field intection
    @Qualifier("laptop") //if no primary annotation is mentioned then laptop will be chosen
    private Computer comp;

    //This is a constructor injection and this is the best option to use
//    public Dev(Laptop laptop) {
//        this.laptop = laptop;
//    }

    //This is a setter injection
//    public void setLaptop(Laptop laptop) {
//        this.laptop = laptop;
//    }

    public void build(){
        comp.compile();
        System.out.println("working on Awesome Project");
    }
}
