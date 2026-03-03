package com.yijian.sample.service;

import com.yijian.sample.mapper.OrderMapper;
import com.yijian.sample.pojo.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

public interface OrderService {
    Order getById(Long id);
    List<Order> getByUserId(Long userId);
    void add(Order order);
    void update(Order order);
    boolean cancelOrder(Long orderId);
}
