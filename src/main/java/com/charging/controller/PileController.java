package com.charging.controller;

import com.charging.common.Result;
import com.charging.entity.PilePosition;
import com.charging.service.PilePositionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 桩位管理接口
 */
@RestController
@RequestMapping("/pile")
public class PileController {

    @Autowired
    private PilePositionService pilePositionService;

    /** 桩位列表（可按状态过滤：0空闲 1占用 2故障） */
    @GetMapping("/list")
    public Result list(@RequestParam(required = false) Integer status) {
        List<PilePosition> list = (status == null)
                ? pilePositionService.findAll()
                : pilePositionService.findByStatus(status);
        return Result.success(list);
    }

    /** 桩位详情 */
    @GetMapping("/{id}")
    public Result detail(@PathVariable Integer id) {
        return Result.success(pilePositionService.findById(id));
    }

    /** 新增桩位 */
    @PostMapping
    public Result add(@RequestBody PilePosition pile) {
        pilePositionService.add(pile);
        return Result.success("新增成功", pile.getId());
    }

    /** 修改桩位 */
    @PutMapping("/{id}")
    public Result update(@PathVariable Integer id, @RequestBody PilePosition pile) {
        pile.setId(id);
        pilePositionService.update(pile);
        return Result.success("修改成功", null);
    }

    /** 更新桩位状态 */
    @PutMapping("/{id}/status")
    public Result updateStatus(@PathVariable Integer id, @RequestParam Integer status) {
        pilePositionService.updateStatus(id, status);
        return Result.success("状态更新成功", null);
    }

    /** 删除桩位 */
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id) {
        pilePositionService.delete(id);
        return Result.success("删除成功", null);
    }
}
