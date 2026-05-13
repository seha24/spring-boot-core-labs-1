package com.seha.springboot;

import org.springframework.stereotype.Component;

@Component
public class FootballCoach implements Coach{

    @Override
    public String getDailyWorkout() {
        return "practice free kicks for 20 minutes";
    }
}
