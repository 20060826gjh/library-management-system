package com.library.service.impl;

import com.library.entity.BorrowRecord;
import com.library.entity.Book;
import com.library.mapper.BorrowRecordMapper;
import com.library.mapper.BookMapper;
import com.library.service.BorrowService;
import com.library.common.PageResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

/**
 * 借阅服务实现类
 */
@Service
public class BorrowServiceImpl implements BorrowService {

    @Autowired
    private BorrowRecordMapper borrowRecordMapper;

    @Autowired
    private BookMapper bookMapper;

    @Value("${library.borrow.max-borrow-count:5}")
    private Integer maxBorrowCount;

    @Value("${library.borrow.borrow-days:30}")
    private Integer borrowDays;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean borrowBook(Integer userId, Integer bookId, String remark) {
        // 检查用户当前借阅数量
        Integer borrowingCount = borrowRecordMapper.countBorrowingByUserId(userId);
        if (borrowingCount >= maxBorrowCount) {
            return false; // 已达最大借阅数量
        }

        // 检查图书库存
        Book book = bookMapper.selectById(bookId);
        if (book == null || book.getAvailableStock() <= 0) {
            return false; // 库存不足
        }

        // 创建借阅记录
        BorrowRecord record = new BorrowRecord();
        record.setUserId(userId);
        record.setBookId(bookId);
        record.setBorrowDate(new Date());

        // 计算应还日期
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        calendar.add(Calendar.DAY_OF_MONTH, borrowDays);
        record.setDueDate(calendar.getTime());

        record.setStatus(1); // 借出中
        record.setRemark(remark);

        // 插入借阅记录
        int result = borrowRecordMapper.insert(record);
        if (result > 0) {
            // 扣减库存
            bookMapper.updateStock(bookId, -1);
            return true;
        }
        return false;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean returnBook(Integer recordId) {
        BorrowRecord record = borrowRecordMapper.selectById(recordId);
        if (record == null || record.getStatus() == 2) {
            return false; // 记录不存在或已归还
        }

        // 更新借阅记录
        BorrowRecord updateRecord = new BorrowRecord();
        updateRecord.setRecordId(recordId);
        updateRecord.setReturnDate(new Date());
        updateRecord.setStatus(2); // 已归还

        int result = borrowRecordMapper.update(updateRecord);
        if (result > 0) {
            // 恢复库存
            bookMapper.updateStock(record.getBookId(), 1);
            return true;
        }
        return false;
    }

    @Override
    public BorrowRecord getById(Integer recordId) {
        return borrowRecordMapper.selectById(recordId);
    }

    @Override
    public List<BorrowRecord> getByUserId(Integer userId, Integer status) {
        List<BorrowRecord> records = borrowRecordMapper.selectByUserId(userId, status);
        // 设置状态描述
        for (BorrowRecord record : records) {
            record.setStatusDesc(getStatusDesc(record.getStatus()));
        }
        return records;
    }

    @Override
    public PageResult<BorrowRecord> getPage(String keyword, Integer status, Integer pageNum, Integer pageSize) {
        Integer offset = (pageNum - 1) * pageSize;
        List<BorrowRecord> list = borrowRecordMapper.selectPage(keyword, status, offset, pageSize);
        // 设置状态描述
        for (BorrowRecord record : list) {
            record.setStatusDesc(getStatusDesc(record.getStatus()));
        }
        Long total = borrowRecordMapper.selectCount(keyword, status);
        return new PageResult<>(total, list, pageNum, pageSize);
    }

    @Override
    public Integer countBorrowing(Integer userId) {
        return borrowRecordMapper.countBorrowingByUserId(userId);
    }

    @Override
    public int updateOverdueStatus() {
        return borrowRecordMapper.updateOverdueStatus();
    }

    @Override
    public Map<String, Object> getBorrowStats() {
        Map<String, Object> stats = new HashMap<>();
        // 这里可以添加更多统计逻辑
        return stats;
    }

    /**
     * 获取状态描述
     */
    private String getStatusDesc(Integer status) {
        if (status == null) return "";
        switch (status) {
            case 1: return "借出中";
            case 2: return "已归还";
            case 3: return "已超期";
            default: return "未知";
        }
    }
}
