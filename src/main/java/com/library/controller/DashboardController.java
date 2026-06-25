package com.library.controller;

import com.library.entity.Book;
import com.library.service.BookService;
import com.library.service.BorrowService;
import com.library.service.UserService;
import com.library.common.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 仪表盘控制器（统计数据）
 */
@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    @Autowired
    private BookService bookService;

    @Autowired
    private BorrowService borrowService;

    @Autowired
    private UserService userService;

    /**
     * 获取仪表盘统计数据
     */
    @GetMapping("/stats")
    public Result<Map<String, Object>> getStats() {
        Map<String, Object> stats = new HashMap<>();

        // 图书总数
        List<Book> allBooks = bookService.getAll();
        stats.put("totalBooks", allBooks.size());

        // 计算总库存
        int totalStock = 0;
        int availableStock = 0;
        for (Book book : allBooks) {
            if (book.getTotalStock() != null) {
                totalStock += book.getTotalStock();
            }
            if (book.getAvailableStock() != null) {
                availableStock += book.getAvailableStock();
            }
        }
        stats.put("totalStock", totalStock);
        stats.put("availableStock", availableStock);
        stats.put("borrowedStock", totalStock - availableStock);

        // 用户总数
        int totalUsers = userService.getPage(null, 1, Integer.MAX_VALUE).getList().size();
        stats.put("totalUsers", totalUsers);

        // 热门图书
        List<Book> hotBooks = bookService.getHotBooks(10);
        stats.put("hotBooks", hotBooks);

        return Result.success(stats);
    }

    /**
     * 获取分类统计数据
     */
    @GetMapping("/categoryStats")
    public Result<List<Map<String, Object>>> getCategoryStats() {
        // 这里可以实现分类统计逻辑
        return Result.success(null);
    }

    /**
     * 获取借阅趋势数据
     */
    @GetMapping("/borrowTrend")
    public Result<Map<String, Object>> getBorrowTrend() {
        // 这里可以实现借阅趋势统计逻辑
        Map<String, Object> trend = new HashMap<>();
        return Result.success(trend);
    }
}
