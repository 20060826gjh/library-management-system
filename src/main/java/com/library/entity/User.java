package com.library.entity;

import lombok.Data;
import java.util.Date;

/**
 * 用户实体类
 * 对应数据库表：sys_user
 */
@Data
public class User {
    /**
     * 用户ID
     */
    private Integer userId;

    /**
     * 用户名
     */
    private String username;

    /**
     * 密码（BCrypt加密）
     */
    private String password;

    /**
     * 真实姓名
     */
    private String realName;

    /**
     * 邮箱
     */
    private String email;

    /**
     * 电话
     */
    private String phone;

    /**
     * 角色：1-管理员，2-普通用户
     */
    private Integer role;

    /**
     * 状态：1-正常，0-禁用
     */
    private Integer status;

    /**
     * 创建时间
     */
    private Date createTime;
}
