package com.charging.service;

import com.charging.entity.User;

import java.util.List;

public interface UserService {

    List<User> findAll();

    User findById(Integer id);

    /** 注册：用户名重复时抛异常 */
    User register(User user);

    /** 登录：校验用户名密码，成功返回用户 */
    User login(String username, String password);

    /** 余额充值 */
    int recharge(Integer id, Double amount);
}
