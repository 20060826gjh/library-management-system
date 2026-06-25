package com.library.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.servlet.http.HttpSession;

/**
 * 首页控制器
 * 处理根路径跳转和页面路由
 */
@Controller
@RequestMapping("/")
public class IndexController {

    /**
     * 根路径跳转
     * 已登录用户跳转到首页，未登录用户跳转到登录页
     */
    @GetMapping("/")
    public String index(HttpSession session) {
        Object user = session.getAttribute("currentUser");
        if (user != null) {
            return "redirect:/index.html";
        }
        return "redirect:/login.html";
    }

    /**
     * 登录页
     */
    @GetMapping("/login")
    public String login() {
        return "redirect:/login.html";
    }

    /**
     * 注册页
     */
    @GetMapping("/register")
    public String register() {
        return "redirect:/register.html";
    }
}
