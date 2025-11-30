package com.example.dailyeng.controller;

import com.example.dailyeng.controller.vo.BaseResponse;
import com.example.dailyeng.mapper.UserMapper;
import com.example.dailyeng.model.Users;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Resource
    private UserMapper userMapper;

    @PostMapping("/register")
    public BaseResponse register(@RequestBody Users user) {
        return BaseResponse.success(userMapper.insert(user));
    }
}
