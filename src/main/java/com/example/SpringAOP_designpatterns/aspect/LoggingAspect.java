package com.example.SpringAOP_designpatterns.aspect;

import com.example.SpringAOP_designpatterns.dto.Student;
import com.example.SpringAOP_designpatterns.service.StudentService;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {

//    @Before("execution(* com.example.SpringAOP_designpatterns.service.StudentService.createStudent(..))")
//    public void logBeforeMethod(JoinPoint joinPoint) {
//
//        //we cant modify the srgs here but we can do in AOURND
//        Object[] arr = joinPoint.getArgs();
//        System.out.println("before called");
//    }
//
//    //in case of exception it will not be called
//    @AfterReturning(
//            value = "execution(* com.example.SpringAOP_designpatterns.service.StudentService.createStudent(..))",
//            returning = "result")
//    public void logAfterReturningMethod(JoinPoint joinPoint, Student result) {
//        System.out.println("After retruning called with output +" + result.getName());
//
//        //obj got modified cuz it was mutable and strings aret
//        result.setName("temp");
//        result.setAge(1000);
//    }
//
//    @AfterThrowing(
//            value = "execution(* com.example.SpringAOP_designpatterns.service.StudentService.createStudent(..))",
//            throwing = "exception"
//    )
//    public void logAfterThrowingMethod(JoinPoint joinPoint, Throwable exception) {
////       but we cant catch the exception cuz without try we cant
//
//        System.out.println("after throwing method called");
//        System.out.println("exception type: " + exception.getClass().getName() + " msg: " + exception.getMessage());
//    }
//
//    //always will be called not matter exception ot not
//    @After(
//            value = "execution(* com.example.SpringAOP_designpatterns.service.StudentService.createStudent(..))"
//    )
//    public void logAfterMethod(JoinPoint joinPoint) {
//        System.out.println("log after called");
//    }
//
//
//    @Around(
//            value = "execution(* com.example.SpringAOP_designpatterns.service.StudentService.createStudent(..))"
//    )
//    public Object logAroundMethod(ProceedingJoinPoint joinPoint) throws Throwable {
//        System.out.println("log around called before target");
//
//        //modifing arguments
//        Object[] arr = joinPoint.getArgs();
//        arr[1] = "FULLY TEMP DATA";
//
//        try {
//            Object student = joinPoint.proceed(arr);
//            return student;
//        } catch (Throwable e) {
//            throw e;
//        } finally {
//            System.out.println("log around called after target");
//        }
//
//    }

    // .. -> 0 or any num
    //* -> only mentions to a particular ones
    //both depends on the use cases
//    @Before("execution(public * com.example.SpringAOP_designpatterns.service..*(..))")
//    public void logBeforeMethod(){
//        System.out.println("logged before");
//    }

    // cant run this cuz there are many of the internal classed
//    @After("execution(* *(*))")
//    public void logAfterMethod(){
//        System.out.println("logged after");
//    }

    //it is valid
//    @Before("execution(* com.example.SpringAOP_designpatterns.service.StudentService.*(..))")
//    public void logBeforeMethod(){
//        System.out.println("logged before");
//    }

//    //runs for specific class name
//    @After("within(com.example.SpringAOP_designpatterns.service.StudentService..*)")
//    public void logAfterMethod(){
//        System.out.println("logged after");
//    }

    //runs for the method with specific annotation -> could be custom annotation
//    @After("annotation(jdk.jfr.Timestamp)")
//    public void logAfterMethod(){
//        System.out.println("logged after");
//    }

//    StudentService -> bean name is studentService

//    runs for specific bean
//

    //combining multiple designators
//    @Before("within(specific class) && execution(all package)")

//    @Pointcut("within(com.example.SpringAOP_designpatterns.service..*)")
//    public void logPublicServiceMethod(){
//        // always empty
//    }


    //otherwise insted of writing lengthy name
    // we import the whole class as static and write it on top
    @Before("com.example.SpringAOP_designpatterns.aspect.ApplicationPointcuts.conrollerLayer()")
    public void logBeforeMethod(){
        System.out.println("before called");
    }

} 
