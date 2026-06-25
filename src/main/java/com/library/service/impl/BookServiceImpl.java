package com.library.service.impl;

import com.library.entity.Book;
import com.library.mapper.BookMapper;
import com.library.service.BookService;
import com.library.common.PageResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 图书服务实现类
 */
@Service
public class BookServiceImpl implements BookService {

    @Autowired
    private BookMapper bookMapper;

    @Override
    public Book getById(Integer bookId) {
        return bookMapper.selectById(bookId);
    }

    @Override
    public List<Book> getAll() {
        return bookMapper.selectAll();
    }

    @Override
    public PageResult<Book> getPage(String keyword, Integer categoryId, Integer pageNum, Integer pageSize,
                                     String orderBy, String orderType) {
        Integer offset = (pageNum - 1) * pageSize;
        List<Book> list = bookMapper.selectPage(keyword, categoryId, offset, pageSize, orderBy, orderType);
        Long total = bookMapper.selectCount(keyword, categoryId);
        return new PageResult<>(total, list, pageNum, pageSize);
    }

    @Override
    public boolean add(Book book) {
        if (book.getTotalStock() == null) {
            book.setTotalStock(0);
        }
        if (book.getAvailableStock() == null) {
            book.setAvailableStock(book.getTotalStock());
        }
        return bookMapper.insert(book) > 0;
    }

    @Override
    public boolean update(Book book) {
        return bookMapper.update(book) > 0;
    }

    @Override
    public boolean delete(Integer bookId) {
        return bookMapper.deleteById(bookId) > 0;
    }

    @Override
    public List<Book> getHotBooks(Integer limit) {
        return bookMapper.selectHotBooks(limit);
    }
}
