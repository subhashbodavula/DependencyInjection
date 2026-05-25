package com.di;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    public static void main(String[] args ){
    		ApplicationContext context = null;
    		context = new ClassPathXmlApplicationContext("beans.xml");
    		
    		Employee emp = context.getBean(Employee.class , "obj1");
    		
    		System.out.println(emp);
    		
    		Address adr = context.getBean(Address.class , "obj2");
    		
    		System.out.println(adr);
    }
}
