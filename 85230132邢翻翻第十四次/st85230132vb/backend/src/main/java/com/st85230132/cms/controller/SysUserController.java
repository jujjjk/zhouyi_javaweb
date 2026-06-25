package com.st85230132.cms.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.st85230132.cms.common.Result;
import com.st85230132.cms.dto.LoginDTO;
import com.st85230132.cms.dto.RegisterDTO;
import com.st85230132.cms.entity.SysUser;
import com.st85230132.cms.service.SysUserService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/user")
public class SysUserController {

    @Autowired
    private SysUserService sysUserService;

    @PostMapping("/login")
    public Result<Map<String, Object>> login(@RequestBody LoginDTO loginDTO) {
        return Result.success(sysUserService.login(loginDTO));
    }

    @PostMapping("/register")
    public Result<Void> register(@RequestBody RegisterDTO registerDTO) {
        sysUserService.register(registerDTO);
        return Result.success();
    }

    @GetMapping("/list")
    public Result<List<SysUser>> list(HttpServletRequest request) {
        String role = (String) request.getAttribute("role");
        if (!"ADMIN".equals(role)) {
            return Result.error(403, "无权限访问");
        }
        List<SysUser> users = sysUserService.list(new LambdaQueryWrapper<SysUser>()
                .select(SysUser::getId, SysUser::getUsername, SysUser::getEmail,
                        SysUser::getPhone, SysUser::getRole, SysUser::getStatus,
                        SysUser::getCreatedAt)
                .orderByDesc(SysUser::getCreatedAt));
        return Result.success(users);
    }

    @PutMapping("/status/{id}")
    public Result<Void> updateStatus(@PathVariable Long id, @RequestParam Integer status,
                                     HttpServletRequest request) {
        String role = (String) request.getAttribute("role");
        if (!"ADMIN".equals(role)) {
            return Result.error(403, "无权限访问");
        }
        sysUserService.updateStatus(id, status);
        return Result.success();
    }

    @GetMapping("/info")
    public Result<SysUser> getUserInfo(HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        SysUser user = sysUserService.getById(userId);
        user.setPassword(null);
        return Result.success(user);
    }
}
