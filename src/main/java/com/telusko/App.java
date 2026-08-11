package com.telusko;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App
{
    public static void main( String[] args )
    {
        ApplicationContext context=new ClassPathXmlApplicationContext("spring.xml");

        Developer dev=(Developer) context.getBean("dev");
//        dev.setAge(5);
//        System.out.println(dev.getAge());

        dev.build();
    }
}
