package com.st85230132.testproxy03;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

public class JdkProxy implements InvocationHandler {
    private TestDao testDao;
    public Object createProxy(TestDao testDao){
        this.testDao=testDao;
        ClassLoader cld=JdkProxy.class.getClassLoader();
        Class[] clazz=testDao.getClass().getInterfaces();
        return Proxy.newProxyInstance(cld,clazz,this);
    }
    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        MyAspect myAspect=new MyAspect();
        myAspect.check();
        myAspect.log();
        Object obj=method.invoke(testDao,args);
        myAspect.log();
        return obj;
    }
}
