package com.charging.dao;

import com.charging.entity.Billing;

import java.util.List;

public interface BillingDao {

    List<Billing> findAll();

    Billing findById(Integer id);

    List<Billing> findByOrderId(Integer orderId);

    int insert(Billing billing);

    int deleteById(Integer id);
}
