package com.example.dailyeng.controller;

import com.example.dailyeng.common.DateTimeUtils;
import com.example.dailyeng.controller.vo.BaseResponse;
import com.example.dailyeng.mapper.UserWordProgressMapper;
import com.example.dailyeng.model.UserWord;
import com.example.dailyeng.model.UserWordCalendar;
import com.example.dailyeng.model.UserWordProgress;
import com.example.dailyeng.model.UserWordProgressStatus;
import com.example.dailyeng.service.UserWordsService;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.support.StandardServletMultipartResolver;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/api/words")
public class UserWordsController {

    @Resource
    private UserWordProgressMapper userWordProgressMapper;
    @Resource
    private UserWordsService userWordsService;
    @Autowired
    private StandardServletMultipartResolver standardServletMultipartResolver;

    @GetMapping("/all")
    public BaseResponse<List<UserWord>> history(@RequestHeader("userId") Long userId) {
        return BaseResponse.success(userWordProgressMapper.getUserWordByUserId(userId));
    }


    @GetMapping("/to-review")
    public BaseResponse<List<UserWord>> review(@RequestHeader("userId") Long userId) {
        return BaseResponse.success(userWordProgressMapper.getUserWordToReview(userId));
    }

    @GetMapping("/calendar")
    public BaseResponse<List<UserWordCalendar>> calendar(@RequestHeader("userId") Long userId,
                                                         @RequestParam("start") String start,
                                                         @RequestParam("end") String end){
        Date startDate = DateTimeUtils.fromString(start);
        Date endDate = DateTimeUtils.fromString(end);
        if (startDate==null || endDate==null){
            return BaseResponse.error(400);
        }
        return userWordsService.getReviewCalendar(userId, startDate, endDate);
    }


    /**
     * Mark a word as done (mastered) - user is sure this word is remembered
     */
    @PostMapping("/mark-done")
    public BaseResponse<Void> markWordAsDone(
            @RequestHeader("userId") Long userId,
            @RequestParam("wordId") Long wordId) {
        UserWordProgress progress = userWordProgressMapper.getByUserIdAndWordId(userId, wordId);
        if (progress == null) {
            return BaseResponse.error("Word progress not found");
        }
        
        progress.setStatus(UserWordProgressStatus.MASTERED.name());
        progress.setLastReviewedAt(new Date());
        // Set next review to a far future date (e.g., 1 year) since it's mastered
        progress.setNextReviewAt(DateTimeUtils.addDays(new Date(), 365));
        
        userWordProgressMapper.updateById(progress);
        return BaseResponse.success(null);
    }

    /**
     * Move a word to next stage - user successfully completed the review task for this time
     */
    @PostMapping("/next-stage")
    public BaseResponse<Void> moveToNextStage(
            @RequestHeader("userId") Long userId,
            @RequestParam("wordId") Long wordId) {
        UserWordProgress progress = userWordProgressMapper.getByUserIdAndWordId(userId, wordId);
        if (progress == null) {
            return BaseResponse.error("Word progress not found");
        }
        
        // Calculate next review date based on stage (spaced repetition algorithm)
        progress.setLastReviewedAt(DateTimeUtils.getDateIgnoreTime());
        int daysUntilNextReview = calculateDaysForStage(progress.getStage());
        progress.setNextReviewAt(DateTimeUtils.addDays(DateTimeUtils.getDateIgnoreTime(), daysUntilNextReview));

        // record the review history
        recordReviewHistory(progress);
        
        // Update status based on stage (6 is the last stage - mastered)
        if (progress.getStage() < 6) {
            progress.setStatus(UserWordProgressStatus.LEARNING.name());
        } else {
            progress.setStatus(UserWordProgressStatus.MASTERED.name());
        }

        // Increment stage
        progress.setStage(progress.getStage() + 1);
        
        userWordProgressMapper.updateById(progress);
        return BaseResponse.success(null);
    }

    /**
     * Calculate days until next review based on stage (spaced repetition)
     * Stage 0: 1 day
     * Stage 1: 3 days
     * Stage 2: 7 days
     * Stage 3: 14 days
     * Stage 4+: exponential growth (30, 60, 120, etc.)
     */
    private int calculateDaysForStage(int stage) {
        switch (stage) {
            case 0:
                return 1;
            case 1:
                return 3;
            case 2:
                return 7;
            case 3:
                return 14;
            case 4:
                return 30;
            case 5:
                return 60;
            case 6:
                return 120;
            default:
                // For stage 4+, use exponential: 30 * 2^(stage - 4)
                return 30 * (int) Math.pow(2, stage - 4);
        }
    }


    private void recordReviewHistory(UserWordProgress progress){
        switch (progress.getStage()) {
            case 0:
                progress.setReview1(new Date());
                break;
            case 1:
                progress.setReview2(new Date());
                break;
            case 2:
                progress.setReview3(new Date());
                break;
            case 3:
                progress.setReview4(new Date());
                break;
            case 4:
                progress.setReview5(new Date());
                break;
            case 5:
                progress.setReview6(new Date());
                break;
            case 6:
                progress.setReview7(new Date());
                break;
            default:
                break;
        }
    }

    /**
     * TODO
     * 1. when user don't review a word at time, set stage backward
     * 2.
     */

}
