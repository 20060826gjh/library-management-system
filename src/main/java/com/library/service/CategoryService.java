package com.library.service;

import com.library.entity.Category;
import java.util.List;

/**
 * 图书分类服务接口
 */
public interface CategoryService {
    /**
     * 根据ID查询分类
     */
    Category getById(Integer categoryId);

    /**
     * 查询所有分类
     */
    List<Category> getAll();

    /**
     * 根据父分类ID查询子分类
     */
    List<Category> getByParentId(Integer parentId);

    /**
     * 新增分类
     */
    boolean add(Category category);

    /**
     * 更新分类
     */
    boolean update(Category category);

    /**
     * 删除分类
     */
    boolean delete(Integer categoryId);
}
