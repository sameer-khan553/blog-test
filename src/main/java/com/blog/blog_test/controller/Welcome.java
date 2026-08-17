package com.blog.blog_test.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.tags.Param;

@RestController
public class Welcome {

    @GetMapping("/hello/{name}")
    public String hello(@PathVariable String name){
        return "good morning: " + name;
    }

    @GetMapping("/greet")
    public String greet(){
        return "good evening: ";
    }


    @GetMapping("age/{age}")
    public String id(@PathVariable int age){
        if (age < 18){
            return "you are not eligible for voting thank you ";
        }
        else {
            return "you are  eligible for voting move forward :) ";
        }
    }
}
