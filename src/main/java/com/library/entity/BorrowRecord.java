package com.library.entity;

import lombok.Data;
import java.util.Date;

/**
 * 借阅记录实体类
 * 对应数据库表：borrow_record
 */
@Data
public class BorrowRecord {
    /**
     * 记录ID
     */
    private Integer recordId;

    /**
     * 用户ID
     */
    private Integer userId;

    /**
     * 图书ID
     */
    private Integer bookId;

    /**
     * 借阅日期
     */
    private Date borrowDate;

    /**
     * 应还日期
     */
    private Date dueDate;

    /**
     * 实际归还日期
     */
    private Date returnDate;

    /**
     * 状态：1-借出中，2-已归还，3-已超期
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

    /**
     * 创建时间
     */
    private Date createTime;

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
