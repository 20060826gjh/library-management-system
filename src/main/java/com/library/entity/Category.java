package com.library.entity;

import lombok.Data;
import java.util.Date;

/**
 * 图书分类实体类
 * 对应数据库表：book_category
 */
@Data
public class Category {
    /**
     * 分类ID
     */
    private Integer categoryId;

    /**
     * 分类名称
     */
    private String categoryName;

    /**
     * 父分类ID，0表示顶级分类
     */
    private Integer parentId;

    /**
     * 排序序号
     */
    private Integer sortOrder;

    /**
     * 创建时间
     */
    private Date createTime;
}
