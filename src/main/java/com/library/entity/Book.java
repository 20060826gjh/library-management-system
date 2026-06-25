package com.library.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 图书实体类
 * 对应数据库表：book
 */
@Data
public class Book {
    /**
     * 图书ID
     */
    private Integer bookId;

    /**
     * ISBN号
     */
    private String isbn;

    /**
     * 书名
     */
    private String title;

    /**
     * 作者
     */
    private String author;

    /**
     * 出版社
     */
    private String publisher;

    /**
     * 出版日期
     */
    private Date publishDate;

    /**
     * 价格
     */
    private BigDecimal price;

    /**
     * 分类ID
     */
    private Integer categoryId;

    /**
     * 分类名称（关联查询用）
     */
    private String categoryName;

    /**
     * 总馆藏量
     */
    private Integer totalStock;

    /**
     * 可借数量
     */
    private Integer availableStock;

    /**
     * 存放位置
     */
    private String location;

    /**
     * 封面图片URL
     */
    private String coverImage;

    /**
     * 图书简介
     */
    private String description;

    /**
     * 平均评分
     */
    private BigDecimal rating;

    /**
     * 创建时间
     */
    private Date createTime;
}
