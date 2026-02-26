package com.company;

import com.mob_service.Person;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {

//        Method 1 — we are getting bean from the spring container.
//        ApplicationContext context = new ClassPathXmlApplicationContext("bean.xml");
//        Employee employee = (Employee) context.getBean("employee");
//        System.out.println("Employee ID: " + employee.getId());
//        System.out.println("Employee Name: " + employee.getName());

//        Method 2 — we are creating object of the class.
        ApplicationContext c = new AnnotationConfigApplicationContext(configuration.class);
        Employee e = c.getBean(Employee.class);
        System.out.println(e.getClass());
        System.out.println(e.getId());
        System.out.println(e.getName());
        Employee e1 = c.getBean(Employee.class);
//        System.out.println(e.getId());
//        System.out.println(e.getName());
        System.out.println(e==e1);
        Person p = c.getBean(Person.class);
    }
}
