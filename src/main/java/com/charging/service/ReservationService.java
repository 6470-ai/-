package com.charging.service;

import com.charging.entity.Reservation;

import java.util.List;

public interface ReservationService {

    List<Reservation> findAll();

    List<Reservation> findByUserId(Integer userId);

    Reservation findById(Integer id);

    /**
     * 新增预约：校验桩位空闲后占用桩位
     */
    int create(Reservation reservation);

    /**
     * 取消预约：预约状态置为已取消，释放桩位
     */
    int cancel(Integer id);

    int update(Reservation reservation);

    int delete(Integer id);
}
