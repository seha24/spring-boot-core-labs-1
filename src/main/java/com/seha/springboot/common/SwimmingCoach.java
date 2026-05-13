package com.seha.springboot.common;

import org.springframework.stereotype.Component;

@Component
public class SwimmingCoach implements Coach{


    public SwimmingCoach() {
        System.out.println("constructing: " + getClass().getSimpleName());
    }

    @Override
    public String getDailyWorkout() {
        return "front crawl for 30 minutes";
    }
}
