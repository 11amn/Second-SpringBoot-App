package com.kodnest.secondspringbootapp;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class Windows implements OS{

    @Override
    public void operating() {
        System.out.println("Windows is Operating");
    }
}
