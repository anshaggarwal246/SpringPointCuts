package com.example.SpringAOP_designpatterns.aspect;

import org.aspectj.lang.annotation.Pointcut;

public class ApplicationPointcuts {

    @Pointcut("within(com.example.SpringAOP_designpatterns.controller..*)")
    public void conrollerLayer(){

    }

    @Pointcut("within(com.example.SpringAOP_designpatterns.service..*)")
    public void serviceLayer(){

    }
}
