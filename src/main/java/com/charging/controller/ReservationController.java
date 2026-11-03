package com.charging.controller;

import com.charging.common.Result;
import com.charging.entity.Reservation;
import com.charging.service.ReservationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 预约管理接口
 */
@RestController
@RequestMapping("/reservation")
public class ReservationController {

    @Autowired
    private ReservationService reservationService;

    /** 预约列表 */
    @GetMapping("/list")
    public Result list(@RequestParam(required = false) Integer userId) {
        List<Reservation> list = (userId == null)
                ? reservationService.findAll()
                : reservationService.findByUserId(userId);
        return Result.success(list);
    }

    /** 预约详情 */
    @GetMapping("/{id}")
    public Result detail(@PathVariable Integer id) {
        return Result.success(reservationService.findById(id));
    }

    /** 新增预约（自动校验并占用桩位） */
    @PostMapping
    public Result create(@RequestBody Reservation reservation) {
        reservationService.create(reservation);
        return Result.success("预约成功", reservation.getId());
    }

    /** 取消预约（释放桩位） */
    @PutMapping("/{id}/cancel")
    public Result cancel(@PathVariable Integer id) {
        reservationService.cancel(id);
        return Result.success("取消成功", null);
    }

    /** 修改预约 */
    @PutMapping("/{id}")
    public Result update(@PathVariable Integer id, @RequestBody Reservation reservation) {
        reservation.setId(id);
        reservationService.update(reservation);
        return Result.success("修改成功", null);
    }

    /** 删除预约 */
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id) {
        reservationService.delete(id);
        return Result.success("删除成功", null);
    }
}
