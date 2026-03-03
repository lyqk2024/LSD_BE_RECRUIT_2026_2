package com.yijian.sample.service;

import com.yijian.sample.mapper.UserMapper;
import com.yijian.sample.pojo.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

public interface UserService {
    User getById(Long id);
    User getByUsername(String username);
    void add(User user);
    void update(User user);
}
