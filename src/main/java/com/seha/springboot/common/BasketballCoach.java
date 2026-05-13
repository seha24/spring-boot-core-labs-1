package com.seha.springboot.common;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class BasketballCoach implements Coach{

    @Override
    public String getDailyWorkout() {
        return "spot shooting for 15 minutes";
    }
}
