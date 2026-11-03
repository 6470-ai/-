package com.charging.service;

import com.charging.entity.Billing;
import com.charging.entity.ChargeOrder;

import java.util.List;

public interface BillingService {

    List<Billing> findAll();

    Billing findById(Integer id);

    List<Billing> findByOrderId(Integer orderId);

    /**
     * 根据订单生成计费明细并入库，返回生成的计费记录
     * 计费规则：金额 = 充电量(度) × 单价(元/度)
     */
    Billing generate(ChargeOrder order);

    int delete(Integer id);
}
