package com.st85230132.ch44;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class MyAspect {

    // 正确切入点
    @Pointcut("execution(* com.st85230132.ch44.*Dao.*(..))")
    public void myPointcut() {}

    // 前置通知
    @Before("myPointcut()")
    public void before(JoinPoint jp) {
        System.out.println("method before");
    }

    // 后置返回通知（必须正确写 returning，不能乱写！）
    @AfterReturning(pointcut = "myPointcut()", returning = "result")
    public void afterReturning(JoinPoint jp, Object result) {
        System.out.println("method afterReturning");
    }

    // 环绕通知
    @Around("myPointcut()")
    public Object around(ProceedingJoinPoint pjp) throws Throwable {
        Object obj = null;
        try {
            System.out.println("method around before");
            obj = pjp.proceed();
            System.out.println("method around after");
        } catch (Throwable throwable) {
            throwable.printStackTrace();
        }
        return obj;
    }

    // 异常通知
    @AfterThrowing(pointcut = "myPointcut()", throwing = "e")
    public void except(Throwable e) {
        System.out.println("except");
    }

    // 最终通知
    @After("myPointcut()")
    public void after(){
        System.out.println("after");
    }
}