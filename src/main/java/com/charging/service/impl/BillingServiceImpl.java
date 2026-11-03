package com.charging.service.impl;

import com.charging.dao.BillingDao;
import com.charging.entity.Billing;
import com.charging.entity.ChargeOrder;
import com.charging.service.BillingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class BillingServiceImpl implements BillingService {

    @Autowired
    private BillingDao billingDao;

    @Override
    public List<Billing> findAll() {
        return billingDao.findAll();
    }

    @Override
    public Billing findById(Integer id) {
        return billingDao.findById(id);
    }

    @Override
    public List<Billing> findByOrderId(Integer orderId) {
        return billingDao.findByOrderId(orderId);
    }

    @Override
    public Billing generate(ChargeOrder order) {
        Billing billing = new Billing();
        billing.setOrderId(order.getId());
        billing.setPileId(order.getPileId());
        billing.setStartTime(order.getStartTime());
        billing.setEndTime(order.getEndTime());
        billing.setEnergy(order.getEnergy());
        billing.setUnitPrice(order.getUnitPrice());
        billing.setServiceFee(order.getServiceFee());
        billing.setAmount(order.getAmount());

        // 充电时长(分钟)
        int durationMin = 0;
        if (order.getStartTime() != null && order.getEndTime() != null) {
            long diff = order.getEndTime().getTime() - order.getStartTime().getTime();
            durationMin = (int) (diff / (60 * 1000));
            if (durationMin < 0) {
                durationMin = 0;
            }
        }
        billing.setDurationMin(durationMin);
        billing.setCreateTime(new Date());

        billingDao.insert(billing);
        return billing;
    }

    @Override
    public int delete(Integer id) {
        return billingDao.deleteById(id);
    }
}
