package com.st85230132.testproxy03;

public class MyAspect {

    public void check(){
        System.out.println("权限校验/参数校验逻辑");
    }

    public void log(){
        System.out.println("日志记录逻辑");
    }
}
