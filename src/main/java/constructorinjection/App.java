package constructorinjection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    static void main(String[] args) {
        ApplicationContext context
                = new ClassPathXmlApplicationContext
                ("applicationConstructorInjection.xml");
    Car myCar = context.getBean("myCar", Car.class);
    myCar.displayDeatils();
    }
}
