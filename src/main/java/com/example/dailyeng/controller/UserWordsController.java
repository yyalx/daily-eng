package com.example.dailyeng.controller;

import com.example.dailyeng.controller.vo.BaseResponse;
import com.example.dailyeng.mapper.UserWordProgressMapper;
import com.example.dailyeng.model.UserWord;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/words")
public class UserWordsController {

    @Resource
    private UserWordProgressMapper userWordProgressMapper;

    @GetMapping("/all")
    public BaseResponse<List<UserWord>> history(@RequestHeader("userId") Long userId) {
        return BaseResponse.success(userWordProgressMapper.getUserWordByUserId(userId));
    }


    @GetMapping("/to-review")
    public BaseResponse<List<UserWord>> review(@RequestHeader("userId") Long userId) {
        return BaseResponse.success(userWordProgressMapper.getUserWordToReview(userId));
    }


    /**
     * TODO
     * 1. when user don't review a word at time, set stage backward
     * 2.
     */
//
//    @PostMapping("/complete")
//    public BaseResponse<> completeWordStage(
//            @RequestParam("")
//    )

}
