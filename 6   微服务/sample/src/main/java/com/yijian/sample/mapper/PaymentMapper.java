package com.yijian.sample.mapper;

import com.yijian.sample.pojo.PaymentRecord;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface PaymentMapper {
    @Select("SELECT * FROM payment WHERE order_id = #{orderId}")
    PaymentRecord selectByOrderId(Long orderId);

    @Insert("INSERT INTO payment(order_id, amount, status, pay_time) VALUES(#{orderId}, #{amount}, #{status}, #{payTime})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(PaymentRecord record);

    @Select("SELECT * FROM payment WHERE order_id = #{orderId} ORDER BY pay_time DESC LIMIT 1")
    PaymentRecord selectLatestByOrderId(Long orderId);
}
