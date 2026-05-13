package com.seha.springboot.common;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.boot.ConfigurableBootstrapContext;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
//@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
public class FootballCoach implements Coach {

    public FootballCoach() {
        System.out.println("constructing: " + getClass().getSimpleName());
    }

/*
    //init method
    @PostConstruct
    public void initMethod(){
        System.out.printf("some logic after object %s construction...\n",getClass().getSimpleName());
    }

    //destroy method
    @PreDestroy
    public void destroyMethod(){
        System.out.printf("some logic before object %s destruction...\n",getClass().getSimpleName());
    }
*/

    @Override
    public String getDailyWorkout() {
        //return "practice dribbling for 20 minutes";
        return "practice free kicks for 20 minutes";
    }
}
