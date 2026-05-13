package com.seha.springboot.common;

import org.springframework.stereotype.Component;

@Component
public class FootballCoach implements Coach {

    @Override
    public String getDailyWorkout() {
        //return "practice dribbling for 20 minutes";
        return "practice free kicks for 20 minutes";
    }
}
