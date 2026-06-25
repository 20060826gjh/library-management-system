package com.library.controller;

import com.library.entity.Comment;
import com.library.service.CommentService;
import com.library.common.Result;
import com.library.common.PageResult;
import com.library.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.List;

/**
 * 评论控制器
 */
@RestController
@RequestMapping("/api/comment")
public class CommentController {

    @Autowired
    private CommentService commentService;

    /**
     * 根据ID查询评论
     */
    @GetMapping("/{id}")
    public Result<Comment> getById(@PathVariable("id") Integer id) {
        Comment comment = commentService.getById(id);
        if (comment != null) {
            return Result.success(comment);
        }
        return Result.error("评论不存在");
    }

    /**
     * 查询图书的评论列表
     */
    @GetMapping("/list")
    public Result<List<Comment>> getByBookId(@RequestParam Integer bookId) {
        List<Comment> list = commentService.getByBookId(bookId);
        return Result.success(list);
    }

    /**
     * 分页查询评论
     */
    @GetMapping("/page")
    public Result<PageResult<Comment>> getPage(@RequestParam Integer bookId,
                                               @RequestParam(defaultValue = "1") Integer pageNum,
                                               @RequestParam(defaultValue = "10") Integer pageSize) {
        PageResult<Comment> page = commentService.getPage(bookId, pageNum, pageSize);
        return Result.success(page);
    }

    /**
     * 查询用户的评论列表
     */
    @GetMapping("/myComments")
    public Result<List<Comment>> getMyComments(HttpSession session) {
        User user = (User) session.getAttribute("loginUser");
        if (user == null) {
            return Result.error(401, "未登录");
        }
        List<Comment> list = commentService.getByUserId(user.getUserId());
        return Result.success(list);
    }

    /**
     * 新增评论
     */
    @PostMapping("/add")
    public Result<String> add(@RequestBody Comment comment, HttpSession session) {
        User user = (User) session.getAttribute("loginUser");
        if (user == null) {
            return Result.error(401, "未登录");
        }
        comment.setUserId(user.getUserId());
        boolean result = commentService.add(comment);
        if (result) {
            return Result.success("评论成功");
        }
        return Result.error("评论失败");
    }

    /**
     * 更新评论
     */
    @PostMapping("/update")
    public Result<String> update(@RequestBody Comment comment) {
        boolean result = commentService.update(comment);
        if (result) {
            return Result.success("更新成功");
        }
        return Result.error("更新失败");
    }

    /**
     * 删除评论
     */
    @PostMapping("/delete/{id}")
    public Result<String> delete(@PathVariable("id") Integer id) {
        boolean result = commentService.delete(id);
        if (result) {
            return Result.success("删除成功");
        }
        return Result.error("删除失败");
    }
}
