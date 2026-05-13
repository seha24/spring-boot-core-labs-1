package com.seha.springboot.common;

import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.boot.ConfigurableBootstrapContext;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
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
