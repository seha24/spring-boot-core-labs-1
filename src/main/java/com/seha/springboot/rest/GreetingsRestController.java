package com.seha.springboot.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetingsRestController {

    //expose  "/" that returns "hello"
    @GetMapping("/")
    public String greeting() {
        return "hello!";
    }

    @GetMapping("/workout")
    public String train() {
        return "go to the gym";
    }

}
