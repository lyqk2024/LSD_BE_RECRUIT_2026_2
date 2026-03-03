package com.yijian.sample.controller;

import com.yijian.sample.pojo.*;
import com.yijian.sample.service.OrderService;
import com.yijian.sample.service.PaymentService;
import com.yijian.sample.service.ProductService;
import com.yijian.sample.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class SampleController {
    @Autowired
    private UserService userService;
    @Autowired
    private ProductService productService;
    @Autowired
    private OrderService orderService;
    @Autowired
    private PaymentService paymentService;

    // 1. 用户注册
    @PostMapping("/user/register")
    public Result register(@RequestBody User user) {
        if (userService.getByUsername(user.getUsername()) != null) {
            return Result.error("用户名已存在");
        }
        userService.add(user);
        return Result.success("注册成功");
    }

    // 2. 用户登录
    @PostMapping("/user/login")
    public Result<User> login(@RequestBody LoginRequest request) {
        User user = userService.getByUsername(request.getUsername());
        if (user == null || !user.getPassword().equals(request.getPassword())) {
            return Result.error("用户名或密码错误");
        }
        return Result.success(user);
    }

    // 3. 商品列表
    @GetMapping("/products")
    public Result<List<Product>> getProducts() {
        return Result.success(productService.listAll());
    }

    // 4. 商品详情
    @GetMapping("/product/{id}")
    public Result<Product> getProduct(@PathVariable Long id) {
        Product product = productService.getById(id);
        if (product == null) {
            return Result.error("商品不存在");
        }
        return Result.success(product);
    }

    // 5. 创建订单
    @PostMapping("/order/create")
    public Result<Order> createOrder(@RequestBody OrderRequest request) {
        // 检查用户
        User user = userService.getById(request.getUserId());
        if (user == null) {
            return Result.error("用户不存在");
        }

        // 检查商品
        Product product = productService.getById(request.getProductId());
        if (product == null) {
            return Result.error("商品不存在");
        }

        // 创建订单
        Order order = new Order();
        order.setUserId(user.getId());
        order.setProductId(product.getId());
        order.setAmount(product.getPrice() * request.getQuantity());
        order.setQuantity(request.getQuantity());
        order.setStatus(0); // 0:待支付
        orderService.add(order);

        return Result.success(order);
    }

    // 6. 订单支付
    @PostMapping("/order/pay")
    public Result payOrder(@RequestBody PayRequest request) {
        Order order = orderService.getById(request.getOrderId());
        if (order == null) {
            return Result.error("订单不存在");
        }
        if (order.getStatus() != 0) {
            return Result.error("订单状态不正确");
        }

        // 调用支付
        boolean paySuccess = paymentService.pay(order.getId(), request.getAmount());
        if (!paySuccess) {
            return Result.error("支付失败");
        }

        // 更新订单状态
        order.setStatus(1); // 1:已支付
        orderService.update(order);

        return Result.success("支付成功");
    }

    // 7. 订单查询
    @GetMapping("/order/{id}")
    public Result<OrderVO> getOrder(@PathVariable Long id) {
        Order order = orderService.getById(id);
        if (order == null) {
            return Result.error("订单不存在");
        }

        // 组装数据
        User user = userService.getById(order.getUserId());
        Product product = productService.getById(order.getProductId());

        OrderVO vo = new OrderVO();
        vo.setOrder(order);
        vo.setUserName(user.getUsername());
        vo.setProductName(product.getName());

        return Result.success(vo);
    }

    // 8. 用户订单列表
    @GetMapping("/user/{userId}/orders")
    public Result<List<Order>> getUserOrders(@PathVariable Long userId) {
        if (userService.getById(userId) == null) {
            return Result.error("用户不存在");
        }
        return Result.success(orderService.getByUserId(userId));
    }
}
