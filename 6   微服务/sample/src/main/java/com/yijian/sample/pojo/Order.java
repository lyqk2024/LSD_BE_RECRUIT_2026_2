package com.yijian.sample.pojo;

import lombok.Data;

@Data
public class Order {
    private Long id;
    private Long userId;
    private Long productId;
    private Integer quantity;
    private Double amount;
    private Integer status; // 0:待支付 1:已支付 2:已取消
}
