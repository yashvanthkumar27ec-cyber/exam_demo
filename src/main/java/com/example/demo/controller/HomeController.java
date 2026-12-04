package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController 
public class HomeController {
    @GetMapping("/age")
    public String getMethodName(@RequestParam int age ) {
        if(age>18){
            return "You are eligible to vote";
        }
        else{
            return "You are not eligible to vote";
        }
    }
}
