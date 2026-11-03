package com.charging.service;

import com.charging.entity.ChargeOrder;

import java.util.List;

public interface ChargeOrderService {

    List<ChargeOrder> findAll();

    List<ChargeOrder> findByUserId(Integer userId);

    ChargeOrder findById(Integer id);

    /**
     * 生成充电订单并结算：
     * 1) 按桩位单价与充电量计算订单金额
     * 2) 生成计费明细
     * 3) 释放桩位、回写预约状态
     */
    ChargeOrder createChargingOrder(Integer userId, Integer pileId, Integer reservationId, Double energy);

    int pay(Integer id);

    int complete(Integer id);

    int cancel(Integer id);

    int delete(Integer id);
}
