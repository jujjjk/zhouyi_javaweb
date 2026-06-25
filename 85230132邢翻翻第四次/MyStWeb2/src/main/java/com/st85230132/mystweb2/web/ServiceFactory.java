package com.st85230132.mystweb2.web;

import com.st85230132.mystweb2.service.UserService;

public class ServiceFactory {


    public static ServiceFactory Instance(){    //
        return new ServiceFactory();
    }

    public UserService getUserService(){
        //当我们需要·UserService的时候，都从这里取
        //但此处的逻辑·发生·变化时·，只需要修改此处的逻辑
        /*UserDao dao = new UserDaoForMysql();*/

        return new UserService(DaoFactory.Instance().getUserDao());
    }
}
