package com.example.designpattern.logics.Spring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication
@EnableAspectJAutoProxy
public class SpringRunner {



    public static void main(String[] args) throws NoSuchMethodException {
        ApplicationContext context = SpringApplication.run(com.example.designpattern.DesignPatternApplication.class, args);
//        TestAOPDriver testAOPDriver = context.getBean(TestAOPDriver.class);
//        testAOPDriver.fun();

    }
}

