package com.library.service;

import com.library.entity.User;
import com.library.common.PageResult;

/**
 * 用户服务接口
 */
public interface UserService {
    /**
     * 用户登录
     */
    User login(String username, String password);

    /**
     * 用户注册
     */
    boolean register(User user);

    /**
     * 根据ID查询用户
     */
    User getById(Integer userId);

    /**
     * 根据用户名查询
     */
    User getByUsername(String username);

    /**
     * 分页查询用户
     */
    PageResult<User> getPage(String keyword, Integer pageNum, Integer pageSize);

    /**
     * 新增用户
     */
    boolean add(User user);

    /**
     * 更新用户
     */
    boolean update(User user);

    /**
     * 删除用户
     */
    boolean delete(Integer userId);

    /**
     * 修改密码
     */
    boolean changePassword(Integer userId, String oldPassword, String newPassword);
}
