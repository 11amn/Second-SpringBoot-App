package com.kodnest.secondspringbootapp;

import org.springframework.stereotype.Component;

@Component
public class Linux implements OS{
    @Override
    public void operating() {
        System.out.println("Linux is Operating");
    }
}
