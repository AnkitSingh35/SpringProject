package com.telusko;

import lombok.Data;

@Data
public class Developer {

    private Computer computer;

    public Developer() {
        System.out.println("Developer Constructor");
    }

    public void build(){

        System.out.println("Working on Awesome Project");
        computer.compile();
    }
}
