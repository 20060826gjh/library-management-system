package com.library.controller;

import com.library.entity.User;
import com.library.service.UserService;
import com.library.common.Result;
import com.library.common.PageResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;

/**
 * 用户控制器
 */
@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService userService;

    /**
     * 用户登录
     */
    @PostMapping("/login")
    public Result<User> login(@RequestParam String username,
                              @RequestParam String password,
                              HttpSession session) {
        User user = userService.login(username, password);
        if (user != null) {
            // 不返回密码
            user.setPassword(null);
            session.setAttribute("loginUser", user);
            return Result.success("登录成功", user);
        }
        return Result.error("用户名或密码错误，或账号已被禁用");
    }

    /**
     * 用户注册
     */
    @PostMapping("/register")
    public Result<String> register(@RequestBody User user) {
        boolean result = userService.register(user);
        if (result) {
            return Result.success("注册成功");
        }
        return Result.error("用户名已存在");
    }

    /**
     * 用户登出
     */
    @PostMapping("/logout")
    public Result<String> logout(HttpSession session) {
        session.removeAttribute("loginUser");
        session.invalidate();
        return Result.success("退出成功");
    }

    /**
     * 获取当前登录用户信息
     */
    @GetMapping("/info")
    public Result<User> getCurrentUser(HttpSession session) {
        User user = (User) session.getAttribute("loginUser");
        if (user != null) {
            // 从数据库重新获取最新信息
            User dbUser = userService.getById(user.getUserId());
            dbUser.setPassword(null);
            return Result.success(dbUser);
        }
        return Result.error(401, "未登录");
    }

    /**
     * 根据ID查询用户
     */
    @GetMapping("/{id}")
    public Result<User> getById(@PathVariable("id") Integer id) {
        User user = userService.getById(id);
        if (user != null) {
            user.setPassword(null);
            return Result.success(user);
        }
        return Result.error("用户不存在");
    }

    /**
     * 分页查询用户列表
     */
    @GetMapping("/list")
    public Result<PageResult<User>> list(@RequestParam(required = false) String keyword,
                                         @RequestParam(defaultValue = "1") Integer pageNum,
                                         @RequestParam(defaultValue = "10") Integer pageSize) {
        PageResult<User> page = userService.getPage(keyword, pageNum, pageSize);
        // 移除密码
        for (User user : page.getList()) {
            user.setPassword(null);
        }
        return Result.success(page);
    }

    /**
     * 新增用户
     */
    @PostMapping("/add")
    public Result<String> add(@RequestBody User user) {
        boolean result = userService.add(user);
        if (result) {
            return Result.success("添加成功");
        }
        return Result.error("用户名已存在");
    }

    /**
     * 更新用户信息
     */
    @PostMapping("/update")
    public Result<String> update(@RequestBody User user) {
        boolean result = userService.update(user);
        if (result) {
            return Result.success("更新成功");
        }
        return Result.error("更新失败");
    }

    /**
     * 删除用户
     */
    @PostMapping("/delete/{id}")
    public Result<String> delete(@PathVariable("id") Integer id) {
        boolean result = userService.delete(id);
        if (result) {
            return Result.success("删除成功");
        }
        return Result.error("删除失败");
    }

    /**
     * 修改密码
     */
    @PostMapping("/changePassword")
    public Result<String> changePassword(@RequestParam Integer userId,
                                         @RequestParam String oldPassword,
                                         @RequestParam String newPassword) {
        boolean result = userService.changePassword(userId, oldPassword, newPassword);
        if (result) {
            return Result.success("密码修改成功");
        }
        return Result.error("原密码错误");
    }
}
