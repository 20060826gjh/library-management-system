package com.library.service;

import com.library.entity.Book;
import com.library.common.PageResult;
import java.util.List;

/**
 * 图书服务接口
 */
public interface BookService {
    /**
     * 根据ID查询图书
     */
    Book getById(Integer bookId);

    /**
     * 查询所有图书
     */
    List<Book> getAll();

    /**
     * 分页查询图书
     */
    PageResult<Book> getPage(String keyword, Integer categoryId, Integer pageNum, Integer pageSize,
                             String orderBy, String orderType);

    /**
     * 新增图书
     */
    boolean add(Book book);

    /**
     * 更新图书
     */
    boolean update(Book book);

    /**
     * 删除图书
     */
    boolean delete(Integer bookId);

    /**
     * 查询热门图书
     */
    List<Book> getHotBooks(Integer limit);
}
