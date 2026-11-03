package com.charging.service;

import java.util.Map;

public interface StatsService {

    /**
     * 系统总览统计：
     * pileTotal/pileFree/pileOccupied/pileFault、
     * orderTotal/orderAmount/todayOrderCount/unpaidOrderCount、
     * reservationTotal、hotPiles
     */
    Map<String, Object> overview();
}
