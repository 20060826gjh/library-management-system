package com.library.controller;

import com.library.entity.BorrowRecord;
import com.library.service.BorrowService;
import com.library.common.Result;
import com.library.common.PageResult;
import com.library.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.List;

/**
 * 借阅控制器
 */
@RestController
@RequestMapping("/api/borrow")
public class BorrowController {

    @Autowired
    private BorrowService borrowService;

    /**
     * 借阅图书
     */
    @PostMapping("/borrowBook")
    public Result<String> borrowBook(@RequestParam Integer bookId,
                                     @RequestParam(required = false) String remark,
                                     HttpSession session) {
        User user = (User) session.getAttribute("loginUser");
        if (user == null) {
            return Result.error(401, "未登录");
        }
        boolean result = borrowService.borrowBook(user.getUserId(), bookId, remark);
        if (result) {
            return Result.success("借阅成功");
        }
        return Result.error("借阅失败，可能已达最大借阅数量或库存不足");
    }

    /**
     * 归还图书
     */
    @PostMapping("/returnBook/{recordId}")
    public Result<String> returnBook(@PathVariable("recordId") Integer recordId) {
        boolean result = borrowService.returnBook(recordId);
        if (result) {
            return Result.success("归还成功");
        }
        return Result.error("归还失败");
    }

    /**
     * 根据ID查询借阅记录
     */
    @GetMapping("/{id}")
    public Result<BorrowRecord> getById(@PathVariable("id") Integer id) {
        BorrowRecord record = borrowService.getById(id);
        if (record != null) {
            return Result.success(record);
        }
        return Result.error("记录不存在");
    }

    /**
     * 查询当前用户的借阅记录
     */
    @GetMapping("/myRecords")
    public Result<List<BorrowRecord>> getMyRecords(@RequestParam(required = false, defaultValue = "0") Integer status,
                                                    HttpSession session) {
        User user = (User) session.getAttribute("loginUser");
        if (user == null) {
            return Result.error(401, "未登录");
        }
        List<BorrowRecord> list = borrowService.getByUserId(user.getUserId(), status);
        return Result.success(list);
    }

    /**
     * 查询用户的借阅记录
     */
    @GetMapping("/user/{userId}")
    public Result<List<BorrowRecord>> getByUserId(@PathVariable("userId") Integer userId,
                                                  @RequestParam(required = false, defaultValue = "0") Integer status) {
        List<BorrowRecord> list = borrowService.getByUserId(userId, status);
        return Result.success(list);
    }

    /**
     * 分页查询借阅记录
     */
    @GetMapping("/list")
    public Result<PageResult<BorrowRecord>> list(@RequestParam(required = false) String keyword,
                                                 @RequestParam(required = false, defaultValue = "0") Integer status,
                                                 @RequestParam(defaultValue = "1") Integer pageNum,
                                                 @RequestParam(defaultValue = "10") Integer pageSize) {
        PageResult<BorrowRecord> page = borrowService.getPage(keyword, status, pageNum, pageSize);
        return Result.success(page);
    }

    /**
     * 查询用户当前借阅数量
     */
    @GetMapping("/count")
    public Result<Integer> countBorrowing(HttpSession session) {
        User user = (User) session.getAttribute("loginUser");
        if (user == null) {
            return Result.error(401, "未登录");
        }
        Integer count = borrowService.countBorrowing(user.getUserId());
        return Result.success(count);
    }

    /**
     * 更新超期状态
     */
    @PostMapping("/updateOverdue")
    public Result<Integer> updateOverdueStatus() {
        int count = borrowService.updateOverdueStatus();
        return Result.success("更新了" + count + "条超期记录", count);
    }
}
