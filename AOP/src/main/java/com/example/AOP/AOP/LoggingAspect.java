package com.example.AOP.AOP;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

//    @Before("execution(* com.example.AOP.Service.CalculatorService.add(..))")
//    public void beforeAdd(JoinPoint joinPoint) {
//        System.out.println("Before add");
//    }
//
//    @After("execution(* com.example.AOP.Service.CalculatorService.add(..))")
//    public void afterAdd(JoinPoint joinPoint) {
//        System.out.println("After add");
//    }

    @Pointcut("execution (* com.example.AOP.Service.*.*(..))")
    public void myPoincut() {
    }

//    @Before("myPoincut()")
//    public void beforeRunOperation(JoinPoint joinPoint) {
//        System.out.println("Before : " + joinPoint.getSignature().getName());
//    }
//
//    @After("myPoincut()")
//    public void afterRunOperation(JoinPoint joinPoint) {
//        System.out.println("After : " +joinPoint.getSignature().getName());
//    }

    @Around("myPoincut()")
    public Object aroundRunOperation(ProceedingJoinPoint joinPoint) throws Throwable {
        System.out.println("Before : " + joinPoint.getSignature().getName());
        long startTime = System.currentTimeMillis();
        Object result = joinPoint.proceed();
        long endTime = System.currentTimeMillis();
        long duration = endTime - startTime;
        System.out.println("After : " + joinPoint.getSignature().getName());
        System.out.println("Duration : " + duration + " ms");
        return result;
    }
}