package com.yijian.sample.pojo;

import lombok.Data;

import java.util.Date;

@Data
public class PaymentRecord {
    private Long id;
    private Long orderId;
    private Double amount;
    private Integer status; // 1:成功 2:失败
    private Date payTime;
}
