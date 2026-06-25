package com.library.mapper;

import com.library.entity.Comment;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 评论Mapper接口
 */
@Mapper
public interface CommentMapper {
    /**
     * 根据ID查询评论
     */
    Comment selectById(@Param("commentId") Integer commentId);

    /**
     * 查询图书的评论列表
     */
    List<Comment> selectByBookId(@Param("bookId") Integer bookId);

    /**
     * 查询用户的评论列表
     */
    List<Comment> selectByUserId(@Param("userId") Integer userId);

    /**
     * 分页查询评论
     */
    List<Comment> selectPage(@Param("bookId") Integer bookId,
                             @Param("offset") Integer offset,
                             @Param("pageSize") Integer pageSize);

    /**
     * 查询评论总数
     */
    Long selectCount(@Param("bookId") Integer bookId);

    /**
     * 新增评论
     */
    int insert(Comment comment);

    /**
     * 更新评论
     */
    int update(Comment comment);

    /**
     * 删除评论
     */
    int deleteById(@Param("commentId") Integer commentId);
}
