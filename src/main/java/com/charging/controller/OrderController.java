package com.charging.controller;

import com.charging.common.Result;
import com.charging.entity.ChargeOrder;
import com.charging.service.ChargeOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 订单管理接口
 */
@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private ChargeOrderService chargeOrderService;

    /** 订单列表 */
    @GetMapping("/list")
    public Result list(@RequestParam(required = false) Integer userId) {
        List<ChargeOrder> list = (userId == null)
                ? chargeOrderService.findAll()
                : chargeOrderService.findByUserId(userId);
        return Result.success(list);
    }

    /** 订单详情 */
    @GetMapping("/{id}")
    public Result detail(@PathVariable Integer id) {
        return Result.success(chargeOrderService.findById(id));
    }

    /**
     * 生成充电订单并结算（计费规则：金额 = 充电量 × 单价）
     * 请求参数：userId, pileId, reservationId(可空), energy(度)
     */
    @PostMapping("/create")
    public Result create(@RequestParam Integer userId,
                         @RequestParam Integer pileId,
                         @RequestParam(required = false) Integer reservationId,
                         @RequestParam Double energy) {
        ChargeOrder order = chargeOrderService.createChargingOrder(userId, pileId, reservationId, energy);
        return Result.success("订单生成并计费成功", order);
    }

    /** 订单支付 */
    @PutMapping("/{id}/pay")
    public Result pay(@PathVariable Integer id) {
        chargeOrderService.pay(id);
        return Result.success("支付成功", null);
    }

    /** 订单完成 */
    @PutMapping("/{id}/complete")
    public Result complete(@PathVariable Integer id) {
        chargeOrderService.complete(id);
        return Result.success("订单完成", null);
    }

    /** 订单取消 */
    @PutMapping("/{id}/cancel")
    public Result cancel(@PathVariable Integer id) {
        chargeOrderService.cancel(id);
        return Result.success("取消成功", null);
    }

    /** 删除订单 */
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id) {
        chargeOrderService.delete(id);
        return Result.success("删除成功", null);
    }
}
