package com.example.dailyeng.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.dailyeng.model.UserWord;
import com.example.dailyeng.model.UserWordProgress;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

@Mapper
public interface UserWordProgressMapper extends BaseMapper<UserWordProgress> {
    UserWordProgress getByUserIdAndWordId(@Param("userId") Long userId, @Param("wordId") Long wordId);

    List<UserWord> getUserWordByUserId(@Param("userId") Long userId);
    List<UserWord> getUserWordToReview(@Param("userId") Long userId);

    Integer countByCreatedAt(@Param("createAt") Date createAt, @Param("userId") Long userId);

    Integer getMaxGroupNum(@Param("userId") Long userId);

    List<UserWordProgress> getByReviewBetween(@Param("startDate") Date startDate, @Param("endDate") Date endDate, @Param("userId") Long userId);

    List<UserWordProgress> getByNextReviewBetween(@Param("startDate") Date startDate, @Param("endDate") Date endDate, @Param("userId") Long userId);
}

