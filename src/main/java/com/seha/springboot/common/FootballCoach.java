package com.seha.springboot.common;

import org.springframework.stereotype.Component;

@Component
public class FootballCoach implements Coach {

    public FootballCoach() {
        System.out.println("constructing: " + getClass().getSimpleName());
    }

    @Override
    public String getDailyWorkout() {
        //return "practice dribbling for 20 minutes";
        return "practice free kicks for 20 minutes";
    }
}
