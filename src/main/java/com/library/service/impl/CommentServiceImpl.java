package com.library.service.impl;

import com.library.entity.Comment;
import com.library.mapper.CommentMapper;
import com.library.mapper.BookMapper;
import com.library.service.CommentService;
import com.library.common.PageResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 评论服务实现类
 */
@Service
public class CommentServiceImpl implements CommentService {

    @Autowired
    private CommentMapper commentMapper;

    @Autowired
    private BookMapper bookMapper;

    @Override
    public Comment getById(Integer commentId) {
        return commentMapper.selectById(commentId);
    }

    @Override
    public List<Comment> getByBookId(Integer bookId) {
        return commentMapper.selectByBookId(bookId);
    }

    @Override
    public List<Comment> getByUserId(Integer userId) {
        return commentMapper.selectByUserId(userId);
    }

    @Override
    public PageResult<Comment> getPage(Integer bookId, Integer pageNum, Integer pageSize) {
        Integer offset = (pageNum - 1) * pageSize;
        List<Comment> list = commentMapper.selectPage(bookId, offset, pageSize);
        Long total = commentMapper.selectCount(bookId);
        return new PageResult<>(total, list, pageNum, pageSize);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean add(Comment comment) {
        int result = commentMapper.insert(comment);
        if (result > 0) {
            // 更新图书评分
            bookMapper.updateRating(comment.getBookId());
            return true;
        }
        return false;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean update(Comment comment) {
        int result = commentMapper.update(comment);
        if (result > 0) {
            // 更新图书评分
            Comment dbComment = commentMapper.selectById(comment.getCommentId());
            bookMapper.updateRating(dbComment.getBookId());
            return true;
        }
        return false;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean delete(Integer commentId) {
        Comment comment = commentMapper.selectById(commentId);
        if (comment == null) {
            return false;
        }
        int result = commentMapper.deleteById(commentId);
        if (result > 0) {
            // 更新图书评分
            bookMapper.updateRating(comment.getBookId());
            return true;
        }
        return false;
    }
}
