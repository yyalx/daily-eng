package com.example.dailyeng.model;

import java.util.Date;

/**
 * join table - user_word_progress and words
 */
public class UserWord {
    private Long progressId;
    private Long userId;
    private Long wordId;
    private Integer stage;
    private Float easeFactor;
    private Date lastReviewedAt;
    private Date nextReviewAt;
    private String status;
    private Date createdAt;

    private String word;
    private String translation;
    private String phonetic;
    private String exampleSentence;

    public UserWord() {
    }

    public Long getProgressId() {
        return progressId;
    }

    public void setProgressId(Long progressId) {
        this.progressId = progressId;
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

    public String getWord() {
        return word;
    }

    public void setWord(String word) {
        this.word = word;
    }

    public String getTranslation() {
        return translation;
    }

    public void setTranslation(String translation) {
        this.translation = translation;
    }

    public String getPhonetic() {
        return phonetic;
    }

    public void setPhonetic(String phonetic) {
        this.phonetic = phonetic;
    }

    public String getExampleSentence() {
        return exampleSentence;
    }

    public void setExampleSentence(String exampleSentence) {
        this.exampleSentence = exampleSentence;
    }
}
