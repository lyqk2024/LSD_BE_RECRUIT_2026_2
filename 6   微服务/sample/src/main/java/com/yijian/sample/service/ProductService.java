package com.yijian.sample.service;

import com.yijian.sample.mapper.ProductMapper;
import com.yijian.sample.pojo.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

public interface ProductService {
    Product getById(Long id);
    List<Product> listAll();
    void add(Product product);
    void update(Product product);
    boolean reduceStock(Long productId, Integer quantity);
}
