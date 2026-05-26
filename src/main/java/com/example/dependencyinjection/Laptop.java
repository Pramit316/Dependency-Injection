package com.example.dependencyinjection;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
//writing primary tells the compiler to use this in case of ambiguity
@Primary
public class Laptop implements Computer{

    public void compile() {
        System.out.println("Compiling with 404 bugs");
    }
}
