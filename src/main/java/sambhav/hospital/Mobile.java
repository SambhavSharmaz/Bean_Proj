package sambhav.hospital;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import sambhav.hospital.service.Airtel;

public class Mobile {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("Airtel");
        Airtel a = context.getBean("airtel", Airtel.class);
        a.call();
    }
}
