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
    public BaseResponse<Integer> register(@RequestBody Users user) {
        return BaseResponse.success(userMapper.insert(user));
    }


    @PostMapping("/login")
    public BaseResponse<Users> login(@RequestBody Users user) {
        Users dbUser = userMapper.selectByUsername(user.getUsername());
        if (dbUser == null) {
            return BaseResponse.error("user not exist");
        }else {
            if (dbUser.getPassword().equals(user.getPassword())) {
                return BaseResponse.success(dbUser);
            } else {
                return BaseResponse.error("wrong password");
            }
        }
    }
}
