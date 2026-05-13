package com.seha.springboot.common;

public class VolleyCoach implements Coach{

    public VolleyCoach() {
        System.out.println("constructing: " + getClass().getSimpleName());
    }

    @Override
    public String getDailyWorkout() {
        return "practice shooting";
    }
}
