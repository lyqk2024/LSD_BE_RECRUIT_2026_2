package com.yijian.sample.service.Impl;

import com.yijian.sample.mapper.PaymentMapper;
import com.yijian.sample.pojo.PaymentRecord;
import com.yijian.sample.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class PaymentServiceImpl implements PaymentService {
    @Autowired
    private PaymentMapper paymentMapper;

    @Override
    public boolean pay(Long orderId, Double amount) {
        // 参数校验
        if (orderId == null || amount == null || amount <= 0) {
            return false;
        }

        // 模拟支付处理
        try {


            if (true) {
                PaymentRecord record = new PaymentRecord();
                record.setOrderId(orderId);
                record.setAmount(amount);
                record.setStatus(1); // 成功
                record.setPayTime(new Date());
                paymentMapper.insert(record);
                return true;
            } else {
                // 记录失败
                PaymentRecord record = new PaymentRecord();
                record.setOrderId(orderId);
                record.setAmount(amount);
                record.setStatus(2); // 失败
                record.setPayTime(new Date());
                paymentMapper.insert(record);
                return false;
            }
        } catch (Exception e) {
            Thread.currentThread().interrupt();
            return false;
        }
    }

    @Override
    public PaymentRecord getByOrderId(Long orderId) {
        if (orderId == null) {
            return null;
        }
        return paymentMapper.selectByOrderId(orderId);
    }
}
