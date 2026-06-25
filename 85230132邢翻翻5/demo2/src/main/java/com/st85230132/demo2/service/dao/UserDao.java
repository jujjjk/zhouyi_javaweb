package com.st85230132.demo2.service.dao;

import com.st85230132.demo2.domain.UserInfo;

public interface UserDao {

    //根据用户名获取密码·
//    String getUserPassword(String userName);


    UserInfo getUserInfoByUserName(String userName);
}
