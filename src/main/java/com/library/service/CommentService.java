package com.library.service;

import com.library.entity.Comment;
import com.library.common.PageResult;
import java.util.List;

/**
 * 评论服务接口
 */
public interface CommentService {
    /**
     * 根据ID查询评论
     */
    Comment getById(Integer commentId);

    /**
     * 查询图书的评论列表
     */
    List<Comment> getByBookId(Integer bookId);

    /**
     * 查询用户的评论列表
     */
    List<Comment> getByUserId(Integer userId);

    /**
     * 分页查询评论
     */
    PageResult<Comment> getPage(Integer bookId, Integer pageNum, Integer pageSize);

    /**
     * 新增评论
     */
    boolean add(Comment comment);

    /**
     * 更新评论
     */
    boolean update(Comment comment);

    /**
     * 删除评论
     */
    boolean delete(Integer commentId);
}
