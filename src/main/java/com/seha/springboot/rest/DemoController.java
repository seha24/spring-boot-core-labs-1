package com.seha.springboot.rest;


import com.seha.springboot.common.Coach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

    private Coach myCoach;


    //define a constructor for dependency injection
    @Autowired
    public DemoController(@Qualifier("footballCoach") Coach coach){
        System.out.println("constructing: " + getClass().getSimpleName());
        this.myCoach = coach;
    }

/*
    //define a constructor for dependency injection
    @Autowired
    public DemoController(Coach coach){
        this.myCoach = coach;
    }
*/


/*
    //define a setter for dependency injection
    @Autowired
    public void setCoach(Coach coach){
        this.myCoach = coach;
    }
 */

    @GetMapping("/dailyworkout")
    public String getDailyWorkout(){
        return myCoach.getDailyWorkout();
    }

}
