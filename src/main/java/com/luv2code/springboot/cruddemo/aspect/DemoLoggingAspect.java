package com.luv2code.springboot.cruddemo.aspect;

import java.util.logging.Logger;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class DemoLoggingAspect {

    // Setup Logger
    private Logger myLogger = Logger.getLogger(getClass().getName());

    // Setup pointcut declarations
    @Pointcut("execution(* com.luv2code.springboot.cruddemo.controller.*.*(..))")
    private void forControllerPackage() {}

    @Pointcut("execution(* com.luv2code.springboot.cruddemo.service.*.*(..))")
    private void forServicePackage() {}

    @Pointcut("execution(* com.luv2code.springboot.cruddemo.dao.*.*(..))")
    private void forDaoPackage() {}

    // Combine according to need
    @Pointcut("forControllerPackage() || forServicePackage() || forDaoPackage()")
    private void forAppFlow() {}


    // Creating @Before advices
    @Before("forAppFlow()")
    public void before(JoinPoint theJoinPoint) {
        // display method called
        String method = theJoinPoint.getSignature().toShortString();
        myLogger.info("=====>>> in @Before calling method: " + method);

        // display arguments in method
        Object[] args = theJoinPoint.getArgs();

        for(Object arg : args) {
            myLogger.info("=====>>> Argument: " + arg);
        }
    }


    // creating @AfterReturning Advice
    @AfterReturning(
        pointcut = "forAppFlow()",
        returning = "theResult"
    )
    public void afterReturning(JoinPoint theJoinPoint, Object theResult) {
        // display method called
        String method = theJoinPoint.getSignature().toShortString();
        myLogger.info("=====>>> in @AfterReturning from method: " + method);

        myLogger.info("=====>>> Result: " + theResult);
    }
}
