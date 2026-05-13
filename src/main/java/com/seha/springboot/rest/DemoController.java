package com.seha.springboot.rest;


import com.seha.springboot.common.Coach;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

    private Coach myCoach;


    //define a constructor for dependency injection
    @Autowired
    public DemoController(@Qualifier("idVolley1234") Coach coach1)
    {
        System.out.println("constructing: " + getClass().getSimpleName());
        this.myCoach = coach1;
    }

    @GetMapping("/dailyworkout")
    public String getDailyWorkout(){
        return myCoach.getDailyWorkout();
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

/*
    //define a constructor for dependency injection
    @Autowired
    public DemoController(@Qualifier("footballCoach") Coach coach1,
                            @Qualifier("footballCoach") Coach coach2)
    {
        System.out.println("constructing: " + getClass().getSimpleName());
        this.myCoach = coach1;
        this.anotherCoach = coach2;
    }
*/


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


/*
    @GetMapping("/checkbeans")
     public String check() {
        return "comparing beans: myCoach == anotherCoach: " + (myCoach == anotherCoach);
    }
*/

}
