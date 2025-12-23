package com.example.dailyeng.model;

import com.example.dailyeng.common.DateTimeUtils;
import lombok.Data;

import java.util.Date;

@Data
public class UserWordProgress {
    private Long id;
    private Long userId;
    private Long wordId;
    private Integer stage;
    private Float easeFactor;
    private Date lastReviewedAt;
    private Date nextReviewAt;
    private String status;
    private Date createdAt;
    private Integer groupNum;

    private Date review1;
    private Date review2;
    private Date review3;
    private Date review4;
    private Date review5;
    private Date review6;
    private Date review7;

    public UserWordProgress() {}

    public UserWordProgress(Long userId, Long wordId) {
        this.userId = userId;
        this.wordId = wordId;
        stage = 0;
        easeFactor = 2.5F;
//        lastReviewedAt = ;
        nextReviewAt = DateTimeUtils.addDays(DateTimeUtils.getDateIgnoreTime(), 1);
        status = UserWordProgressStatus.NEW.name();
        createdAt = DateTimeUtils.getDateIgnoreTime();
    }

    public void reset(){
        stage = 0;
        easeFactor = 2.5F;
//        lastReviewedAt = DateTimeUtils.getDateIgnoreTime();
        nextReviewAt = DateTimeUtils.addDays(DateTimeUtils.getDateIgnoreTime(), 1);
        status = UserWordProgressStatus.NEW.name();
        createdAt = DateTimeUtils.getDateIgnoreTime();
        review1 = null;
        review2 = null;
        review3 = null;
        review4 = null;
        review5 = null;
        review6 = null;
        review7 = null;
    }

}
