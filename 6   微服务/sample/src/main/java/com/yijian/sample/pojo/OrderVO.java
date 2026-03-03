package com.yijian.sample.pojo;

import lombok.Data;

@Data
public class OrderVO {
    private Order order;
    private String userName;
    private String productName;
}
