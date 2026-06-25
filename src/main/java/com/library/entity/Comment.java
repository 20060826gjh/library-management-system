package com.library.entity;

import lombok.Data;
import java.util.Date;

/**
 * 图书评论实体类
 * 对应数据库表：book_comment
 */
@Data
public class Comment {
    /**
     * 评论ID
     */
    private Integer commentId;

    /**
     * 图书ID
     */
    private Integer bookId;

    /**
     * 用户ID
     */
    private Integer userId;

    /**
     * 评论内容
     */
    private String content;

    /**
     * 评分：1-5星
     */
    private Integer rating;

    /**
     * 评论时间
     */
    private Date createTime;

    // 关联查询字段
    /**
     * 用户名
     */
    private String username;

    /**
     * 真实姓名
     */
    private String realName;

    /**
     * 书名
     */
    private String bookTitle;
}
