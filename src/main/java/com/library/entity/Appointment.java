package com.library.entity;

import lombok.Data;
import java.util.Date;

/**
 * 预约实体类
 * 对应数据库表：appointment
 */
@Data
public class Appointment {
    /**
     * 预约ID
     */
    private Integer appointId;

    /**
     * 用户ID
     */
    private Integer userId;

    /**
     * 图书ID
     */
    private Integer bookId;

    /**
     * 预约时间
     */
    private Date appointTime;

    /**
     * 通知状态：0-未通知，1-已通知
     */
    private Integer notifyStatus;

    /**
     * 状态：1-待处理，2-已完成，3-已取消
     */
    private Integer status;

    /**
     * 状态描述
     */
    private String statusDesc;

    /**
     * 备注
     */
    private String remark;

    // 关联查询字段
    /**
     * 书名
     */
    private String bookTitle;

    /**
     * 作者
     */
    private String bookAuthor;

    /**
     * 用户名
     */
    private String username;

    /**
     * 真实姓名
     */
    private String realName;
}
