package com.st85230132.cms.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.st85230132.cms.dto.LoginDTO;
import com.st85230132.cms.dto.RegisterDTO;
import com.st85230132.cms.entity.SysUser;

import java.util.Map;

public interface SysUserService extends IService<SysUser> {
    Map<String, Object> login(LoginDTO loginDTO);
    void register(RegisterDTO registerDTO);
    void updateStatus(Long userId, Integer status);
}
