package com.charging.controller;

import com.charging.common.Result;
import com.charging.service.BillingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 计费管理接口
 */
@RestController
@RequestMapping("/billing")
public class BillingController {

    @Autowired
    private BillingService billingService;

    /** 计费明细列表 */
    @GetMapping("/list")
    public Result list() {
        return Result.success(billingService.findAll());
    }

    /** 按订单查询计费明细 */
    @GetMapping("/order/{orderId}")
    public Result listByOrder(@PathVariable Integer orderId) {
        return Result.success(billingService.findByOrderId(orderId));
    }

    /** 计费明细详情 */
    @GetMapping("/{id}")
    public Result detail(@PathVariable Integer id) {
        return Result.success(billingService.findById(id));
    }

    /** 删除计费明细 */
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id) {
        billingService.delete(id);
        return Result.success("删除成功", null);
    }
}
