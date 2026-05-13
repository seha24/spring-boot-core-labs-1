package com.seha.springboot.config;

import com.seha.springboot.common.Coach;
import com.seha.springboot.common.VolleyCoach;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SportConfig {

    @Bean("idVolley1234")
    public Coach volleyCoach(){ // the Bean id defaults to volleyCoach, the method name
        return new VolleyCoach();
    }

}
