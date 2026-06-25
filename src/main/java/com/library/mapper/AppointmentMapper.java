package com.library.mapper;

import com.library.entity.Appointment;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 预约Mapper接口
 */
@Mapper
public interface AppointmentMapper {
    /**
     * 根据ID查询预约
     */
    Appointment selectById(@Param("appointId") Integer appointId);

    /**
     * 查询用户的预约列表
     */
    List<Appointment> selectByUserId(@Param("userId") Integer userId);

    /**
     * 查询图书的预约列表
     */
    List<Appointment> selectByBookId(@Param("bookId") Integer bookId);

    /**
     * 分页查询预约
     */
    List<Appointment> selectPage(@Param("keyword") String keyword,
                                 @Param("status") Integer status,
                                 @Param("offset") Integer offset,
                                 @Param("pageSize") Integer pageSize);

    /**
     * 查询预约总数
     */
    Long selectCount(@Param("keyword") String keyword,
                     @Param("status") Integer status);

    /**
     * 新增预约
     */
    int insert(Appointment appointment);

    /**
     * 更新预约
     */
    int update(Appointment appointment);

    /**
     * 删除预约
     */
    int deleteById(@Param("appointId") Integer appointId);

    /**
     * 查询图书的第一个待处理预约
     */
    Appointment selectFirstPendingByBookId(@Param("bookId") Integer bookId);
}
