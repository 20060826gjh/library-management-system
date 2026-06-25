package com.library.service;

import com.library.entity.Appointment;
import com.library.common.PageResult;
import java.util.List;

/**
 * 预约服务接口
 */
public interface AppointmentService {
    /**
     * 根据ID查询预约
     */
    Appointment getById(Integer appointId);

    /**
     * 查询用户的预约列表
     */
    List<Appointment> getByUserId(Integer userId);

    /**
     * 查询图书的预约列表
     */
    List<Appointment> getByBookId(Integer bookId);

    /**
     * 分页查询预约
     */
    PageResult<Appointment> getPage(String keyword, Integer status, Integer pageNum, Integer pageSize);

    /**
     * 新增预约
     */
    boolean add(Appointment appointment);

    /**
     * 更新预约
     */
    boolean update(Appointment appointment);

    /**
     * 取消预约
     */
    boolean cancel(Integer appointId);

    /**
     * 删除预约
     */
    boolean delete(Integer appointId);

    /**
     * 处理预约（图书归还后通知第一个预约用户）
     */
    boolean processAppointment(Integer bookId);
}
