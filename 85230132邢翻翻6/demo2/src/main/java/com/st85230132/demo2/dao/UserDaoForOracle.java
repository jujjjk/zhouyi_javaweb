package com.st85230132.demo2.dao;

import com.st85230132.demo2.domain.UserInfo;
import com.st85230132.demo2.service.dao.UserDao;
import java.util.List;

public class UserDaoForOracle implements UserDao {

    @Override
    public String getUserPasswordByUsername(String userName) {
        return null;
    }

    @Override
    public UserInfo getUserInfoByUserName(String userName) {
        return null;
    }

    @Override
    public List<UserInfo> getAllUsers() {
        return null;
    }
}