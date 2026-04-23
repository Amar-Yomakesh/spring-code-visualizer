package com.amar.spring;

import com.amar.spring.controller.BasicController;
import com.amar.spring.util.TwoPointer;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

import java.util.*;

@Slf4j
@SpringBootApplication
@EnableScheduling
public class Application {
    static{
        log.info("executing static block");
        int x = 10;
        log.info("logging int x = ", x);
    }
    int a = m1();

    int m1(){
        log.info("returning m1");
        return 1;

    }

    public static void main(String[] args) { SpringApplication.run(Application.class, args); }
//        BasicController basicController = new BasicController();
//
//        Integer[] num = {-5, -2, 3, 4, 6};
//        int target = 7;
//        Integer[] result = TwoPointer.stortedSum(num, target);
//        log.info("returning result: {}", result);

    //}
}
