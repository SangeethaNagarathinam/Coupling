package org.example.componentscan;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    static void main(String[] args) {
        ApplicationContext context
                = new ClassPathXmlApplicationContext
                ("componentScanDemo.xml");
    Employee emp = context.getBean("employee", Employee.class);
        System.out.println(emp.toString());
    }
}
