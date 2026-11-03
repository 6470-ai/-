package com.charging.controller;

import com.charging.common.Result;
import com.charging.service.StatsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 统计总览接口
 */
@RestController
@RequestMapping("/stats")
public class StatsController {

    @Autowired
    private StatsService statsService;

    /** 系统总览统计 */
    @GetMapping("/overview")
    public Result overview() {
        return Result.success(statsService.overview());
    }
}
