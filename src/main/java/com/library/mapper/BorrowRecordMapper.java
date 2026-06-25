package com.library.mapper;

import com.library.entity.BorrowRecord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 借阅记录Mapper接口
 */
@Mapper
public interface BorrowRecordMapper {
    /**
     * 根据ID查询借阅记录
     */
    BorrowRecord selectById(@Param("recordId") Integer recordId);

    /**
     * 查询用户的借阅记录
     */
    List<BorrowRecord> selectByUserId(@Param("userId") Integer userId,
                                      @Param("status") Integer status);

    /**
     * 查询图书的借阅记录
     */
    List<BorrowRecord> selectByBookId(@Param("bookId") Integer bookId);

    /**
     * 分页查询借阅记录
     */
    List<BorrowRecord> selectPage(@Param("keyword") String keyword,
                                  @Param("status") Integer status,
                                  @Param("offset") Integer offset,
                                  @Param("pageSize") Integer pageSize);

    /**
     * 查询借阅记录总数
     */
    Long selectCount(@Param("keyword") String keyword,
                     @Param("status") Integer status);

    /**
     * 新增借阅记录
     */
    int insert(BorrowRecord record);

    /**
     * 更新借阅记录
     */
    int update(BorrowRecord record);

    /**
     * 删除借阅记录
     */
    int deleteById(@Param("recordId") Integer recordId);

    /**
     * 查询用户当前借阅数量
     */
    Integer countBorrowingByUserId(@Param("userId") Integer userId);

    /**
     * 更新超期状态
     */
    int updateOverdueStatus();

    /**
     * 查询借阅统计（按日期）
     */
    List<BorrowRecord> selectBorrowStats(@Param("startDate") String startDate,
                                         @Param("endDate") String endDate);
}
