package com.charging.service.impl;

import com.charging.dao.ChargeOrderDao;
import com.charging.dao.PilePositionDao;
import com.charging.dao.ReservationDao;
import com.charging.dao.UserDao;
import com.charging.entity.ChargeOrder;
import com.charging.entity.PilePosition;
import com.charging.entity.Reservation;
import com.charging.entity.User;
import com.charging.service.BillingService;
import com.charging.service.ChargeOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@Service
public class ChargeOrderServiceImpl implements ChargeOrderService {

    @Autowired
    private ChargeOrderDao chargeOrderDao;

    @Autowired
    private PilePositionDao pilePositionDao;

    @Autowired
    private ReservationDao reservationDao;

    @Autowired
    private UserDao userDao;

    @Autowired
    private BillingService billingService;

    /** 每单固定服务费(元) */
    private static final double SERVICE_FEE = 2.00;

    @Override
    public List<ChargeOrder> findAll() {
        return chargeOrderDao.findAll();
    }

    @Override
    public List<ChargeOrder> findByUserId(Integer userId) {
        return chargeOrderDao.findByUserId(userId);
    }

    @Override
    public ChargeOrder findById(Integer id) {
        return chargeOrderDao.findById(id);
    }

    @Override
    @Transactional
    public ChargeOrder createChargingOrder(Integer userId, Integer pileId, Integer reservationId, Double energy) {
        PilePosition pile = pilePositionDao.findById(pileId);
        if (pile == null) {
            throw new RuntimeException("桩位不存在");
        }
        if (energy == null || energy <= 0) {
            throw new RuntimeException("充电量必须大于0");
        }

        Date startTime = new Date();
        Date endTime = new Date(startTime.getTime() + (long) (energy / pile.getPower() * 60 * 60 * 1000));
        // 简单预估时长（分钟）= energy / power * 60

        ChargeOrder order = new ChargeOrder();
        order.setOrderNo(generateOrderNo());
        order.setUserId(userId);
        order.setPileId(pileId);
        order.setReservationId(reservationId);
        order.setStartTime(startTime);
        order.setEndTime(endTime);
        order.setEnergy(energy);
        order.setUnitPrice(pile.getUnitPrice());
        // 计费规则：合计 = 电费(充电量 × 单价) + 每单固定服务费
        double amount = energy * pile.getUnitPrice() + SERVICE_FEE;
        order.setServiceFee(SERVICE_FEE);
        order.setAmount(Math.round(amount * 100) / 100.0);
        order.setStatus(0); // 待支付

        chargeOrderDao.insert(order);

        // 生成计费明细
        billingService.generate(order);

        // 释放桩位
        pilePositionDao.updateStatus(pileId, 0);

        // 若关联预约，回写为已使用
        if (reservationId != null) {
            reservationDao.updateStatus(reservationId, 1);
        }
        return order;
    }

    @Override
    @Transactional
    public int pay(Integer id) {
        ChargeOrder order = chargeOrderDao.findById(id);
        if (order == null) {
            throw new RuntimeException("订单不存在");
        }
        if (order.getStatus() != null && order.getStatus() != 0) {
            throw new RuntimeException("当前状态不可支付");
        }
        User user = userDao.findById(order.getUserId());
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }
        if (user.getBalance() == null || user.getBalance() < order.getAmount()) {
            throw new RuntimeException("余额不足，请先充值（当前余额 "
                    + (user.getBalance() == null ? 0 : user.getBalance()) + " 元，需支付 " + order.getAmount() + " 元）");
        }
        // 扣减余额并更新订单状态
        userDao.updateBalance(order.getUserId(), -order.getAmount());
        return chargeOrderDao.updateStatus(id, 1); // 待支付 -> 已支付
    }

    @Override
    public int complete(Integer id) {
        ChargeOrder order = chargeOrderDao.findById(id);
        if (order == null) {
            throw new RuntimeException("订单不存在");
        }
        return chargeOrderDao.updateStatus(id, 2); // 已支付 -> 已完成
    }

    @Override
    public int cancel(Integer id) {
        ChargeOrder order = chargeOrderDao.findById(id);
        if (order == null) {
            throw new RuntimeException("订单不存在");
        }
        if (order.getStatus() != null && order.getStatus() != 0) {
            throw new RuntimeException("订单已支付，无法取消");
        }
        return chargeOrderDao.updateStatus(id, 3);
    }

    @Override
    public int delete(Integer id) {
        return chargeOrderDao.deleteById(id);
    }

    private String generateOrderNo() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
        return "CP" + sdf.format(new Date()) + (int) (Math.random() * 9000 + 1000);
    }
}
