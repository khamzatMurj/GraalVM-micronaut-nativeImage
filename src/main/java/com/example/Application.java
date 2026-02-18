package com.example;

import io.micronaut.core.annotation.ReflectionConfig;
import io.micronaut.runtime.Micronaut;



public class Application {

    public static void main(String[] args) {
        Micronaut.run(Application.class, args);
    }
}
