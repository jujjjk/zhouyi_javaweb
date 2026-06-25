package com.st85230132.mvcdemo.controller;

import com.st85230132.mvcdemo.model.User;
import com.st85230132.mvcdemo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import javax.servlet.http.HttpSession;

/**
 * 登录控制器
 */
@Controller
public class LoginController {

    @Autowired
    private UserService userService;

    /**
     * 登录页面
     */
    @RequestMapping(value = "/login", method = RequestMethod.GET)
    public String toLogin() {
        return "login";
    }

    /**
     * 执行登录
     */
    @RequestMapping(value = "/login", method = RequestMethod.POST)
    public String doLogin(String username, String password, Model model, HttpSession session) {
        User user = userService.login(username, password);

        if (user != null) {
            // 登录成功，存入 session
            session.setAttribute("loginUser", user);
            return "redirect:/user/list";
        } else {
            // 登录失败
            model.addAttribute("error", "用户名或密码错误！");
            model.addAttribute("username", username);
            return "login";
        }
    }

    /**
     * 退出登录
     */
    @RequestMapping(value = "/logout", method = RequestMethod.GET)
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
