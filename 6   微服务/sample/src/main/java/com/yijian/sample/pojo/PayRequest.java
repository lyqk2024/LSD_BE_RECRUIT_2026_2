package com.yijian.sample.pojo;

import lombok.Data;

@Data
public class PayRequest {
    private Long orderId;
    private Double amount;
}