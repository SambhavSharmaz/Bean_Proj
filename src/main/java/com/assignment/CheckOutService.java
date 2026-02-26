package com.assignment;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import java.util.Scanner;

public class CheckOutService {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("UPI/Credit: ");
        String method = sc.nextLine();
        ApplicationContext a = new AnnotationConfigApplicationContext(configuration.class);
        Payment p;
//        if(method.equals("upi") || method.equals("credit")){
//            p = a.getBean(method.toLowerCase() + "Payment", Payment.class);
//        } else {
//            System.out.println("invalid");
//            return;
//        }
        switch (method.toLowerCase()) {
            case "upi":
                p = a.getBean(UpiPayment.class);
                break;
            case "credit":
                p = a.getBean(CreditPayment.class);
                break;
            default:
                System.out.println("invalid");
                return;
        }
        System.out.print("Enter the amount: ");
        double amount = sc.nextDouble();
        p.processPayment(amount);
    }
}
