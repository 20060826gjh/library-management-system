package com.library.mapper;

import com.library.entity.Book;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 图书Mapper接口
 */
@Mapper
public interface BookMapper {
    /**
     * 根据ID查询图书
     */
    Book selectById(@Param("bookId") Integer bookId);

    /**
     * 查询所有图书
     */
    List<Book> selectAll();

    /**
     * 分页查询图书（支持关键词搜索）
     */
    List<Book> selectPage(@Param("keyword") String keyword,
                          @Param("categoryId") Integer categoryId,
                          @Param("offset") Integer offset,
                          @Param("pageSize") Integer pageSize,
                          @Param("orderBy") String orderBy,
                          @Param("orderType") String orderType);

    /**
     * 查询图书总数
     */
    Long selectCount(@Param("keyword") String keyword,
                     @Param("categoryId") Integer categoryId);

    /**
     * 新增图书
     */
    int insert(Book book);

    /**
     * 更新图书
     */
    int update(Book book);

    /**
     * 删除图书
     */
    int deleteById(@Param("bookId") Integer bookId);

    /**
     * 更新库存
     */
    int updateStock(@Param("bookId") Integer bookId,
                    @Param("count") Integer count);

    /**
     * 更新评分
     */
    int updateRating(@Param("bookId") Integer bookId);

    /**
     * 查询热门图书
     */
    List<Book> selectHotBooks(@Param("limit") Integer limit);
}
