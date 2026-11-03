package com.charging.service.impl;

import com.charging.dao.ChargeOrderDao;
import com.charging.dao.PilePositionDao;
import com.charging.dao.ReservationDao;
import com.charging.service.StatsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class StatsServiceImpl implements StatsService {

    @Autowired
    private PilePositionDao pilePositionDao;

    @Autowired
    private ChargeOrderDao chargeOrderDao;

    @Autowired
    private ReservationDao reservationDao;

    @Override
    public Map<String, Object> overview() {
        Map<String, Object> map = new HashMap<>();
        // 桩位统计
        map.put("pileTotal", pilePositionDao.countAll());
        map.put("pileFree", pilePositionDao.countByStatus(0));
        map.put("pileOccupied", pilePositionDao.countByStatus(1));
        map.put("pileFault", pilePositionDao.countByStatus(2));
        // 订单统计
        map.put("orderTotal", chargeOrderDao.countAll());
        map.put("orderAmount", chargeOrderDao.sumAmount());
        map.put("todayOrderCount", chargeOrderDao.countToday());
        map.put("unpaidOrderCount", chargeOrderDao.countByStatus(0));
        // 预约统计
        map.put("reservationTotal", reservationDao.countAll());
        // 热门桩位（按订单数 Top 3）
        map.put("hotPiles", chargeOrderDao.countGroupByPile(3));
        return map;
    }
}
