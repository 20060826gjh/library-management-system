package com.library.mapper;

import com.library.entity.Category;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 图书分类Mapper接口
 */
@Mapper
public interface CategoryMapper {
    /**
     * 根据ID查询分类
     */
    Category selectById(@Param("categoryId") Integer categoryId);

    /**
     * 查询所有分类
     */
    List<Category> selectAll();

    /**
     * 根据父分类ID查询子分类
     */
    List<Category> selectByParentId(@Param("parentId") Integer parentId);

    /**
     * 新增分类
     */
    int insert(Category category);

    /**
     * 更新分类
     */
    int update(Category category);

    /**
     * 删除分类
     */
    int deleteById(@Param("categoryId") Integer categoryId);
}
