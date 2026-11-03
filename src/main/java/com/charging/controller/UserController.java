package com.charging.controller;

import com.charging.common.Result;
import com.charging.entity.User;
import com.charging.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 用户接口：注册 / 登录 / 查询 / 充值
 */
@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    /** 用户列表 */
    @GetMapping("/list")
    public Result list() {
        return Result.success(userService.findAll());
    }

    /** 用户详情 */
    @GetMapping("/{id}")
    public Result detail(@PathVariable Integer id) {
        return Result.success(userService.findById(id));
    }

    /** 注册：{"username":"xxx","password":"xxx","phone":"xxx"} */
    @PostMapping("/register")
    public Result register(@RequestBody User user) {
        User u = userService.register(user);
        return Result.success("注册成功", u);
    }

    /** 登录：{"username":"xxx","password":"xxx"} */
    @PostMapping("/login")
    public Result login(@RequestBody User user) {
        User u = userService.login(user.getUsername(), user.getPassword());
        return Result.success("登录成功", u);
    }

    /** 余额充值 */
    @PutMapping("/{id}/recharge")
    public Result recharge(@PathVariable Integer id, @RequestParam Double amount) {
        userService.recharge(id, amount);
        return Result.success("充值成功", userService.findById(id));
    }
}
