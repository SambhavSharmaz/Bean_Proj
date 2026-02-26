package com.mob_service;

import org.springframework.stereotype.Component;

import java.util.ArrayList;

@Component
public class Mobile {

    ArrayList a;

    private int num;
    private String name;

    public int getNum() {
        return num;
    }

    public void setNum(int num) {
        this.num = num;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
