package com.st85230132.mvcdemo.controller;

import com.st85230132.mvcdemo.model.User;
import com.st85230132.mvcdemo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import java.util.List;

/**
 * 用户控制器 —— 传统 Spring MVC 2.0 风格（全部返回视图名）
 */
@Controller
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    /**
     * 用户列表页
     */
    @RequestMapping(value = "/list", method = {RequestMethod.GET, RequestMethod.POST})
    public String list(Model model) {
        List<User> users = userService.findAll();
        model.addAttribute("users", users);
        return "user/list";
    }

    /**
     * 跳转新增页面
     */
    @RequestMapping(value = "/add", method = RequestMethod.GET)
    public String toAdd() {
        return "user/add";
    }

    /**
     * 保存用户
     */
    @RequestMapping(value = "/save", method = RequestMethod.POST)
    public String save(User user) {
        userService.save(user);
        return "redirect:/user/list";
    }

    /**
     * 跳转编辑页面
     */
    @RequestMapping(value = "/edit/{username}", method = RequestMethod.GET)
    public String toEdit(@PathVariable("username") String username, Model model) {
        User user = userService.findByUsername(username);
        model.addAttribute("user", user);
        return "user/edit";
    }

    /**
     * 更新用户
     */
    @RequestMapping(value = "/update", method = RequestMethod.POST)
    public String update(String originalUsername, User user) {
        userService.update(originalUsername, user);
        return "redirect:/user/list";
    }

    /**
     * 删除用户
     */
    @RequestMapping(value = "/delete/{username}", method = RequestMethod.GET)
    public String delete(@PathVariable("username") String username) {
        userService.delete(username);
        return "redirect:/user/list";
    }
}
