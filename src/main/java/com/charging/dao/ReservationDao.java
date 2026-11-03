package com.charging.dao;

import com.charging.entity.Reservation;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

public interface ReservationDao {

    List<Reservation> findAll();

    List<Reservation> findByUserId(Integer userId);

    Reservation findById(Integer id);

    int insert(Reservation reservation);

    int update(Reservation reservation);

    /** 更新预约状态 */
    int updateStatus(@Param("id") Integer id, @Param("status") Integer status);

    /** 统计同一桩位在时间段内有效的预约数（用于冲突校验） */
    int countOverlap(@Param("pileId") Integer pileId, @Param("startTime") Date startTime, @Param("endTime") Date endTime);

    int countAll();

    int deleteById(Integer id);
}
