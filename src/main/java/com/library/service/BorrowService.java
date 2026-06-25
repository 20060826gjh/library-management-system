package com.library.service;

import com.library.entity.BorrowRecord;
import com.library.common.PageResult;
import java.util.List;
import java.util.Map;

/**
 * 借阅服务接口
 */
public interface BorrowService {
    /**
     * 借阅图书
     */
    boolean borrowBook(Integer userId, Integer bookId, String remark);

    /**
     * 归还图书
     */
    boolean returnBook(Integer recordId);

    /**
     * 根据ID查询借阅记录
     */
    BorrowRecord getById(Integer recordId);

    /**
     * 查询用户的借阅记录
     */
    List<BorrowRecord> getByUserId(Integer userId, Integer status);

    /**
     * 分页查询借阅记录
     */
    PageResult<BorrowRecord> getPage(String keyword, Integer status, Integer pageNum, Integer pageSize);

    /**
     * 查询用户当前借阅数量
     */
    Integer countBorrowing(Integer userId);

    /**
     * 更新超期状态
     */
    int updateOverdueStatus();

    /**
     * 获取借阅统计数据
     */
    Map<String, Object> getBorrowStats();
}
