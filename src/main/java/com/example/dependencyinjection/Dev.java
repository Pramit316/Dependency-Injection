package com.example.dependencyinjection;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;

@Component
public class Dev {

    public void build(){
        System.out.println("working on Awesome Project");
    }
}
