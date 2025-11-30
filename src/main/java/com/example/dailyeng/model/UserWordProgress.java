package com.example.dailyeng.model;

import com.example.dailyeng.common.DateTimeUtils;
import com.example.dailyeng.service.UserWordProgressStatus;

import java.util.Date;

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

    public UserWordProgress() {}

    public UserWordProgress(Long userId, Long wordId) {
        this.userId = userId;
        this.wordId = wordId;
        stage = 0;
        easeFactor = 2.5F;
        lastReviewedAt = new Date();
        nextReviewAt = DateTimeUtils.addDays(lastReviewedAt, 1);
        status = UserWordProgressStatus.NEW.name();
        createdAt = new Date();
    }

    public void reset(){
        stage = 0;
        easeFactor = 2.5F;
        lastReviewedAt = new Date();
        nextReviewAt = DateTimeUtils.addDays(lastReviewedAt, 1);
        status = UserWordProgressStatus.NEW.name();
        createdAt = new Date();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getWordId() {
        return wordId;
    }

    public void setWordId(Long wordId) {
        this.wordId = wordId;
    }

    public Integer getStage() {
        return stage;
    }

    public void setStage(Integer stage) {
        this.stage = stage;
    }

    public Float getEaseFactor() {
        return easeFactor;
    }

    public void setEaseFactor(Float easeFactor) {
        this.easeFactor = easeFactor;
    }

    public Date getLastReviewedAt() {
        return lastReviewedAt;
    }

    public void setLastReviewedAt(Date lastReviewedAt) {
        this.lastReviewedAt = lastReviewedAt;
    }

    public Date getNextReviewAt() {
        return nextReviewAt;
    }

    public void setNextReviewAt(Date nextReviewAt) {
        this.nextReviewAt = nextReviewAt;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }
}
