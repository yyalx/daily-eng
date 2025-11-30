package com.example.dailyeng.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.dailyeng.model.UserWord;
import com.example.dailyeng.model.UserWordProgress;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface UserWordProgressMapper extends BaseMapper<UserWordProgress> {
    UserWordProgress getByUserIdAndWordId(@Param("userId") Long userId, @Param("wordId") Long wordId);

    List<UserWord> getUserWordByUserId(@Param("userId") Long userId);
//    List<UserWord> getUserWordByUserIdAndProgress(@Param("userId") Long userId, @Param("status") String status);
    List<UserWord> getUserWordToReview(@Param("userId") Long userId);
}

