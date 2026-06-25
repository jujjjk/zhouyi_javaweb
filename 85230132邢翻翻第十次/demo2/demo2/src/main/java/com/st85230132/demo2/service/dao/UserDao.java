package com.st85230132.demo2.service.dao;

import com.st85230132.demo2.domain.UserInfo;

import java.util.List;

public interface UserDao {

    //根据用户名获取密码·
   // String getUserPasswordByUsername(String userName);

    // ✅ 这里改对了！方法名完全匹配接口
    String getUserPasswordByUsername(String userName);

    UserInfo getUserInfoByUserName(String userName);

    List<UserInfo> getAllUsers();


}
