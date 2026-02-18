package com.example;

import io.micronaut.core.annotation.ReflectiveAccess;

public class StringCapitalizer {

    @ReflectiveAccess
    static String capitalize(String input){
        return input.toUpperCase();
    }
}
