package com.charging.dao;

import com.charging.entity.ChargeOrder;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface ChargeOrderDao {

    List<ChargeOrder> findAll();

    List<ChargeOrder> findByUserId(Integer userId);

    ChargeOrder findById(Integer id);

    ChargeOrder findByOrderNo(String orderNo);

    int insert(ChargeOrder order);

    int update(ChargeOrder order);

    /** 更新订单状态 */
    int updateStatus(@Param("id") Integer id, @Param("status") Integer status);

    int countAll();

    /** 已支付+已完成订单金额合计 */
    Double sumAmount();

    /** 今日新增订单数 */
    int countToday();

    /** 按状态统计数量 */
    int countByStatus(Integer status);

    /** 按桩位统计订单数（热门桩位） */
    List<java.util.Map<String, Object>> countGroupByPile(Integer limit);

    int deleteById(Integer id);
}
