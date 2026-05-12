package com.seha.springboot.rest;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetingsRestController {

    @Value("${coach.name}")
    private String coachName;

    @Value("${team.name}")
    private String teamName;

    @GetMapping("/teaminfo")
    public String getTeamInfo(){
        return "coach " + coachName + ", team name: " + teamName;
    }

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
