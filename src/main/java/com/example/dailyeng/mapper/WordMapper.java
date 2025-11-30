package com.example.dailyeng.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.dailyeng.model.UserWordProgress;
import com.example.dailyeng.model.Words;
import org.apache.ibatis.annotations.*;

@Mapper
public interface WordMapper extends BaseMapper<Words> {
    Words selectByWord(@Param("word") String word);
}
