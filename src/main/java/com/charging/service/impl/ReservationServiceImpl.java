package com.charging.service.impl;

import com.charging.dao.PilePositionDao;
import com.charging.dao.ReservationDao;
import com.charging.entity.PilePosition;
import com.charging.entity.Reservation;
import com.charging.service.ReservationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ReservationServiceImpl implements ReservationService {

    @Autowired
    private ReservationDao reservationDao;

    @Autowired
    private PilePositionDao pilePositionDao;

    @Override
    public List<Reservation> findAll() {
        return reservationDao.findAll();
    }

    @Override
    public List<Reservation> findByUserId(Integer userId) {
        return reservationDao.findByUserId(userId);
    }

    @Override
    public Reservation findById(Integer id) {
        return reservationDao.findById(id);
    }

    @Override
    @Transactional
    public int create(Reservation reservation) {
        PilePosition pile = pilePositionDao.findById(reservation.getPileId());
        if (pile == null) {
            throw new RuntimeException("桩位不存在");
        }
        if (pile.getStatus() != null && pile.getStatus() != 0) {
            throw new RuntimeException("该桩位当前不可预约（已被占用或故障）");
        }
        // 时间段冲突校验
        int overlap = reservationDao.countOverlap(reservation.getPileId(), reservation.getStartTime(), reservation.getEndTime());
        if (overlap > 0) {
            throw new RuntimeException("该桩位在所选时间段内已有预约，请更换时间段");
        }
        if (reservation.getStatus() == null) {
            reservation.setStatus(0); // 待使用
        }
        int rows = reservationDao.insert(reservation);
        // 预约成功后占用桩位，避免重复预约
        pilePositionDao.updateStatus(reservation.getPileId(), 1);
        return rows;
    }

    @Override
    @Transactional
    public int cancel(Integer id) {
        Reservation reservation = reservationDao.findById(id);
        if (reservation == null) {
            throw new RuntimeException("预约不存在");
        }
        if (reservation.getStatus() != null && reservation.getStatus() == 1) {
            throw new RuntimeException("该预约已使用，无法取消");
        }
        int rows = reservationDao.updateStatus(id, 2);
        // 释放桩位
        pilePositionDao.updateStatus(reservation.getPileId(), 0);
        return rows;
    }

    @Override
    public int update(Reservation reservation) {
        return reservationDao.update(reservation);
    }

    @Override
    public int delete(Integer id) {
        return reservationDao.deleteById(id);
    }
}
