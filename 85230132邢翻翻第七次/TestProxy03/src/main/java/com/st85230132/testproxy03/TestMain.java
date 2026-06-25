package com.st85230132.testproxy03;

public class TestMain {
    public static void main(String[] arg){
        JdkProxy jp =new JdkProxy();
        TestDao td=new TestDaoImpl();

        TestDao tdAdvice=(TestDao) jp.createProxy(td);

        tdAdvice.save();
        System.out.println("++++++++++++");
        tdAdvice.delete();
        System.out.println("++++++++++++");

        tdAdvice.update();
        System.out.println("++++++++++++");
    }
}
