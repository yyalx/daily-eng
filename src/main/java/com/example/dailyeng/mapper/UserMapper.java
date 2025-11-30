package com.example.dailyeng.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.dailyeng.model.Users;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface UserMapper extends BaseMapper<Users> {
    Users selectByUsername(@Param("username") String username);
}
