package com.yijian.sample.service;

import com.yijian.sample.mapper.PaymentMapper;
import com.yijian.sample.pojo.PaymentRecord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

public interface PaymentService {

    boolean pay(Long orderId, Double amount);
    PaymentRecord getByOrderId(Long orderId);
}
