package com.yijian.sample.mapper;

import com.yijian.sample.pojo.Order;

import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface OrderMapper {
    @Select("SELECT * FROM orders WHERE id = #{id}")
    Order selectById(Long id);

    @Select("SELECT * FROM orders WHERE user_id = #{userId}")
    List<Order> selectByUserId(Long userId);

    @Insert("INSERT INTO orders(user_id, product_id, quantity, amount, status) VALUES(#{userId}, #{productId}, #{quantity}, #{amount}, #{status})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Order order);

    @Update("UPDATE orders SET status = #{status} WHERE id = #{id}")
    void update(Order order);
}
