package com.assignment;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class UpiPayment implements Payment{
    @Override
    public void processPayment(double amount) {
        System.out.println("Upi amount: " + amount);
    }
}
