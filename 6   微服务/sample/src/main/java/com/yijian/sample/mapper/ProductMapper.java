package com.yijian.sample.mapper;

import com.yijian.sample.pojo.Product;
import org.apache.ibatis.annotations.*;


import java.util.List;

@Mapper
public interface ProductMapper {
    @Select("SELECT * FROM product WHERE id = #{id}")
    Product selectById(Long id);

    @Select("SELECT * FROM product")
    List<Product> selectAll();

    @Insert("INSERT INTO product(name, price, stock) VALUES(#{name}, #{price}, #{stock})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Product product);

    @Update("UPDATE product SET stock = #{stock} WHERE id = #{id}")
    void update(Product product);
}
