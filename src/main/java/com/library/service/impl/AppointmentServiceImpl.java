package com.library.service.impl;

import com.library.entity.Appointment;
import com.library.mapper.AppointmentMapper;
import com.library.service.AppointmentService;
import com.library.common.PageResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 预约服务实现类
 */
@Service
public class AppointmentServiceImpl implements AppointmentService {

    @Autowired
    private AppointmentMapper appointmentMapper;

    @Override
    public Appointment getById(Integer appointId) {
        return appointmentMapper.selectById(appointId);
    }

    @Override
    public List<Appointment> getByUserId(Integer userId) {
        List<Appointment> list = appointmentMapper.selectByUserId(userId);
        for (Appointment app : list) {
            app.setStatusDesc(getStatusDesc(app.getStatus()));
        }
        return list;
    }

    @Override
    public List<Appointment> getByBookId(Integer bookId) {
        return appointmentMapper.selectByBookId(bookId);
    }

    @Override
    public PageResult<Appointment> getPage(String keyword, Integer status, Integer pageNum, Integer pageSize) {
        Integer offset = (pageNum - 1) * pageSize;
        List<Appointment> list = appointmentMapper.selectPage(keyword, status, offset, pageSize);
        for (Appointment app : list) {
            app.setStatusDesc(getStatusDesc(app.getStatus()));
        }
        Long total = appointmentMapper.selectCount(keyword, status);
        return new PageResult<>(total, list, pageNum, pageSize);
    }

    @Override
    public boolean add(Appointment appointment) {
        if (appointment.getStatus() == null) {
            appointment.setStatus(1); // 待处理
        }
        return appointmentMapper.insert(appointment) > 0;
    }

    @Override
    public boolean update(Appointment appointment) {
        return appointmentMapper.update(appointment) > 0;
    }

    @Override
    public boolean cancel(Integer appointId) {
        Appointment appointment = new Appointment();
        appointment.setAppointId(appointId);
        appointment.setStatus(3); // 已取消
        return appointmentMapper.update(appointment) > 0;
    }

    @Override
    public boolean delete(Integer appointId) {
        return appointmentMapper.deleteById(appointId) > 0;
    }

    @Override
    public boolean processAppointment(Integer bookId) {
        // 查询第一个待处理的预约
        Appointment appointment = appointmentMapper.selectFirstPendingByBookId(bookId);
        if (appointment != null) {
            // 标记为已通知
            Appointment update = new Appointment();
            update.setAppointId(appointment.getAppointId());
            update.setNotifyStatus(1);
            update.setStatus(2); // 已完成
            return appointmentMapper.update(update) > 0;
        }
        return false;
    }

    /**
     * 获取状态描述
     */
    private String getStatusDesc(Integer status) {
        if (status == null) return "";
        switch (status) {
            case 1: return "待处理";
            case 2: return "已完成";
            case 3: return "已取消";
            default: return "未知";
        }
    }
}
