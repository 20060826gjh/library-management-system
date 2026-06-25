package com.library.controller;

import com.library.entity.Book;
import com.library.service.BookService;
import com.library.common.Result;
import com.library.common.PageResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 图书控制器
 */
@RestController
@RequestMapping("/api/book")
public class BookController {

    @Autowired
    private BookService bookService;

    /**
     * 根据ID查询图书详情
     */
    @GetMapping("/detail/{id}")
    public Result<Book> getById(@PathVariable("id") Integer id) {
        Book book = bookService.getById(id);
        if (book != null) {
            return Result.success(book);
        }
        return Result.error("图书不存在");
    }

    /**
     * 分页查询图书列表
     */
    @GetMapping("/list")
    public Result<PageResult<Book>> list(@RequestParam(required = false) String keyword,
                                         @RequestParam(required = false, defaultValue = "0") Integer categoryId,
                                         @RequestParam(defaultValue = "1") Integer pageNum,
                                         @RequestParam(defaultValue = "10") Integer pageSize,
                                         @RequestParam(required = false) String orderBy,
                                         @RequestParam(required = false, defaultValue = "desc") String orderType) {
        PageResult<Book> page = bookService.getPage(keyword, categoryId, pageNum, pageSize, orderBy, orderType);
        return Result.success(page);
    }

    /**
     * 查询所有图书
     */
    @GetMapping("/all")
    public Result<List<Book>> getAll() {
        List<Book> list = bookService.getAll();
        return Result.success(list);
    }

    /**
     * 新增图书
     */
    @PostMapping("/add")
    public Result<String> add(@RequestBody Book book) {
        boolean result = bookService.add(book);
        if (result) {
            return Result.success("添加成功");
        }
        return Result.error("添加失败");
    }

    /**
     * 更新图书信息
     */
    @PostMapping("/update")
    public Result<String> update(@RequestBody Book book) {
        boolean result = bookService.update(book);
        if (result) {
            return Result.success("更新成功");
        }
        return Result.error("更新失败");
    }

    /**
     * 删除图书
     */
    @PostMapping("/delete/{id}")
    public Result<String> delete(@PathVariable("id") Integer id) {
        boolean result = bookService.delete(id);
        if (result) {
            return Result.success("删除成功");
        }
        return Result.error("删除失败");
    }

    /**
     * 查询热门图书
     */
    @GetMapping("/hot")
    public Result<List<Book>> getHotBooks(@RequestParam(defaultValue = "10") Integer limit) {
        List<Book> list = bookService.getHotBooks(limit);
        return Result.success(list);
    }
}
