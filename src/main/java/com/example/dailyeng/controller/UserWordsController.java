package com.example.dailyeng.controller;

import com.example.dailyeng.mapper.UserWordProgressMapper;
import com.example.dailyeng.model.UserWord;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/words")
public class UserWordsController {

    @Resource
    private UserWordProgressMapper userWordProgressMapper;

    @GetMapping("/all")
    public List<UserWord> history(@RequestHeader("userId") Long userId) {
        return userWordProgressMapper.getUserWordByUserId(userId);
    }

//    @GetMapping("/to-learn")
//    public List<UserWord> learn(@RequestHeader("userId") Long userId) {
//        return userWordProgressMapper.getByUserIdAndProgress(userId, UserWordProgressStatus.NEW.name());
//    }


    @GetMapping("/to-review")
    public List<UserWord> review(@RequestHeader("userId") Long userId) {
        return userWordProgressMapper.getUserWordToReview(userId);
    }

}
