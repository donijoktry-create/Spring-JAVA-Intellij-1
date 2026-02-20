package com.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TestSpring {
    public static void main(String[] args){
        System.out.println("------Using Spring-------");
        ApplicationContext context = new ClassPathXmlApplicationContext("biebari.xml");
        System.out.println("core spring container is ready..."+context);
        System.out.println("Using Spring Constructor Injection");

        Object o1 = context.getBean("x");
        Student ss = (Student) o1;
        System.out.println(ss.getName()+" "+ss.getPhone()+" "+ss.getAddress());

        System.out.println("Using Spring Setter Injection");
        Student gyan = (Student)context.getBean("y");
        System.out.println(gyan.getName()+" "+gyan.getPhone()+" "+gyan.getAddress());


    }
}
