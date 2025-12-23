package com.example.dailyeng.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class UserWordCalendar {
    // in response, format the date as CST time
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date date;
    private String dayOfWeek;
    private List<CalendarList> wordLists;

    @Data
    public static class CalendarList{
        private String listTitle;
        private String status;
        private Integer listNum;
        private List<UserWordProgress> words;
        private Integer wordsCount;
    }
}
