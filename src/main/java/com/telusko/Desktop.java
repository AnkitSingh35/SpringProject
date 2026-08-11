package com.telusko;

import org.springframework.context.annotation.Primary;

public class Desktop implements Computer{
    public Desktop() {
        System.out.println("Desktop constructor");
    }

    @Override
    public void compile() {
        System.out.println("compiling Desktop.....");
    }
}
