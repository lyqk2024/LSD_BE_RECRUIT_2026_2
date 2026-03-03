package com.yijian.sample.service.Impl;

import com.yijian.sample.mapper.ProductMapper;
import com.yijian.sample.pojo.Product;
import com.yijian.sample.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {
    @Autowired
    private ProductMapper productMapper;

    @Override
    public Product getById(Long id) {
        if (id == null || id <= 0) {
            return null;
        }
        return productMapper.selectById(id);
    }

    @Override
    public List<Product> listAll() {
        return productMapper.selectAll();
    }

    @Override
    public void add(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("商品信息不能为空");
        }
        if (product.getName() == null || product.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("商品名称不能为空");
        }
        if (product.getPrice() == null || product.getPrice() <= 0) {
            throw new IllegalArgumentException("商品价格必须大于0");
        }
        if (product.getStock() == null) {
            product.setStock(0);
        }
        productMapper.insert(product);
    }

    @Override
    public void update(Product product) {
        if (product == null || product.getId() == null) {
            throw new IllegalArgumentException("商品信息不完整");
        }
        Product existing = productMapper.selectById(product.getId());
        if (existing == null) {
            throw new RuntimeException("商品不存在");
        }
        productMapper.update(product);
    }

    @Override
    public boolean reduceStock(Long productId, Integer quantity) {
        if (productId == null || quantity == null || quantity <= 0) {
            return false;
        }
        Product product = productMapper.selectById(productId);
        if (product == null) {
            return false;
        }
        if (product.getStock() < quantity) {
            return false;
        }
        // 扣减库存
        product.setStock(product.getStock() - quantity);
        productMapper.update(product);
        return true;
    }
}
