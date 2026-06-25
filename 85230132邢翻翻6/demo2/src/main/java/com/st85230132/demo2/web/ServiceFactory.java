package com.st85230132.demo2.web;

import com.st85230132.demo2.service.UserService;

public class ServiceFactory {

    // 单例（不改你的写法）
    public static ServiceFactory Instance(){
        return new ServiceFactory();
    }

    // 这里彻底改对！
    public UserService getUserService(){
        // 从 Spring 拿 userService Bean ✅
        return (UserService) AppContextFactory.getApplicationContext().getBean("userService");
    }
}