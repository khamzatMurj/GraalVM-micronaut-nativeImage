package com.example;

import io.micronaut.core.annotation.ReflectiveAccess;

public class StringReverser {

    @ReflectiveAccess
    static String reverse(String input){
        return new StringBuilder(input).reverse().toString();
    }




}
