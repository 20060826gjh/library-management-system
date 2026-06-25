package com.library.controller;

import com.library.entity.Appointment;
import com.library.service.AppointmentService;
import com.library.common.Result;
import com.library.common.PageResult;
import com.library.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.List;

/**
 * 预约控制器
 */
@RestController
@RequestMapping("/api/appointment")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;

    /**
     * 根据ID查询预约
     */
    @GetMapping("/{id}")
    public Result<Appointment> getById(@PathVariable("id") Integer id) {
        Appointment appointment = appointmentService.getById(id);
        if (appointment != null) {
            return Result.success(appointment);
        }
        return Result.error("预约不存在");
    }

    /**
     * 查询当前用户的预约列表
     */
    @GetMapping("/myAppointments")
    public Result<List<Appointment>> getMyAppointments(HttpSession session) {
        User user = (User) session.getAttribute("loginUser");
        if (user == null) {
            return Result.error(401, "未登录");
        }
        List<Appointment> list = appointmentService.getByUserId(user.getUserId());
        return Result.success(list);
    }

    /**
     * 查询用户的预约列表
     */
    @GetMapping("/user/{userId}")
    public Result<List<Appointment>> getByUserId(@PathVariable("userId") Integer userId) {
        List<Appointment> list = appointmentService.getByUserId(userId);
        return Result.success(list);
    }

    /**
     * 查询图书的预约列表
     */
    @GetMapping("/book/{bookId}")
    public Result<List<Appointment>> getByBookId(@PathVariable("bookId") Integer bookId) {
        List<Appointment> list = appointmentService.getByBookId(bookId);
        return Result.success(list);
    }

    /**
     * 分页查询预约
     */
    @GetMapping("/list")
    public Result<PageResult<Appointment>> list(@RequestParam(required = false) String keyword,
                                                @RequestParam(required = false, defaultValue = "0") Integer status,
                                                @RequestParam(defaultValue = "1") Integer pageNum,
                                                @RequestParam(defaultValue = "10") Integer pageSize) {
        PageResult<Appointment> page = appointmentService.getPage(keyword, status, pageNum, pageSize);
        return Result.success(page);
    }

    /**
     * 新增预约
     */
    @PostMapping("/add")
    public Result<String> add(@RequestBody Appointment appointment, HttpSession session) {
        User user = (User) session.getAttribute("loginUser");
        if (user == null) {
            return Result.error(401, "未登录");
        }
        appointment.setUserId(user.getUserId());
        boolean result = appointmentService.add(appointment);
        if (result) {
            return Result.success("预约成功");
        }
        return Result.error("预约失败");
    }

    /**
     * 更新预约
     */
    @PostMapping("/update")
    public Result<String> update(@RequestBody Appointment appointment) {
        boolean result = appointmentService.update(appointment);
        if (result) {
            return Result.success("更新成功");
        }
        return Result.error("更新失败");
    }

    /**
     * 取消预约
     */
    @PostMapping("/cancel/{id}")
    public Result<String> cancel(@PathVariable("id") Integer id) {
        boolean result = appointmentService.cancel(id);
        if (result) {
            return Result.success("取消成功");
        }
        return Result.error("取消失败");
    }

    /**
     * 删除预约
     */
    @PostMapping("/delete/{id}")
    public Result<String> delete(@PathVariable("id") Integer id) {
        boolean result = appointmentService.delete(id);
        if (result) {
            return Result.success("删除成功");
        }
        return Result.error("删除失败");
    }
}
