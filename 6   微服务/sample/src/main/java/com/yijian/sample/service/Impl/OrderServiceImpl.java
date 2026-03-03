package com.yijian.sample.service.Impl;

import com.yijian.sample.mapper.OrderMapper;
import com.yijian.sample.pojo.Order;
import com.yijian.sample.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {
    @Autowired
    private OrderMapper orderMapper;

    @Override
    public Order getById(Long id) {
        if (id == null || id <= 0) {
            return null;
        }
        return orderMapper.selectById(id);
    }

    @Override
    public List<Order> getByUserId(Long userId) {
        if (userId == null || userId <= 0) {
            return new ArrayList<>();
        }
        return orderMapper.selectByUserId(userId);
    }

    @Override
    public void add(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("订单信息不能为空");
        }
        if (order.getUserId() == null) {
            throw new IllegalArgumentException("用户ID不能为空");
        }
        if (order.getProductId() == null) {
            throw new IllegalArgumentException("商品ID不能为空");
        }
        if (order.getQuantity() == null || order.getQuantity() <= 0) {
            throw new IllegalArgumentException("商品数量必须大于0");
        }
        if (order.getAmount() == null || order.getAmount() <= 0) {
            throw new IllegalArgumentException("订单金额必须大于0");
        }
        // 设置默认状态为待支付
        if (order.getStatus() == null) {
            order.setStatus(0);
        }
        orderMapper.insert(order);
    }

    @Override
    public void update(Order order) {
        if (order == null || order.getId() == null) {
            throw new IllegalArgumentException("订单信息不完整");
        }
        Order existing = orderMapper.selectById(order.getId());
        if (existing == null) {
            throw new RuntimeException("订单不存在");
        }
        orderMapper.update(order);
    }

    @Override
    public boolean cancelOrder(Long orderId) {
        if (orderId == null) {
            return false;
        }
        Order order = orderMapper.selectById(orderId);
        if (order == null) {
            return false;
        }
        // 只有待支付订单可以取消
        if (order.getStatus() != 0) {
            return false;
        }
        order.setStatus(2); // 2:已取消
        orderMapper.update(order);
        return true;
    }
}
