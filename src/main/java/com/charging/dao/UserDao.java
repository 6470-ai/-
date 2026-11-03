package com.charging.dao;

import com.charging.entity.User;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface UserDao {

    List<User> findAll();

    User findById(Integer id);

    User findByUsername(String username);

    int insert(User user);

    /** 修改余额（正数加，负数减） */
    int updateBalance(@Param("id") Integer id, @Param("delta") Double delta);

    int deleteById(Integer id);
}
