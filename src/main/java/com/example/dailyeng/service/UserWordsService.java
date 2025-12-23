package com.example.dailyeng.service;

import com.example.dailyeng.common.DateTimeUtils;
import com.example.dailyeng.controller.vo.BaseResponse;
import com.example.dailyeng.mapper.UserWordProgressMapper;
import com.example.dailyeng.model.UserWordCalendar;
import com.example.dailyeng.model.UserWordProgress;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class UserWordsService {

    @Resource
    private UserWordProgressMapper userWordProgressMapper;

    /**
     * get review calendar around one week
     */
    public BaseResponse<List<UserWordCalendar>> getReviewCalendar(Long userId, Date startDate, Date endDate){

        Date today = DateTimeUtils.getDateIgnoreTime();

        // get those list which were reviewed
        List<UserWordProgress> reviewHistory = userWordProgressMapper.getByReviewBetween(startDate, endDate, userId);
        if (!today.after(endDate)) {
            // get those list which were to review
            List<UserWordProgress> toReview = userWordProgressMapper.getByNextReviewBetween(startDate, endDate, userId);
            reviewHistory.addAll(toReview);
        }
        // remove duplicates
        reviewHistory = reviewHistory.stream().distinct().collect(Collectors.toList());
        
        List<UserWordCalendar> calendar = groupByDateAndGroupNum(reviewHistory, startDate, endDate);

        // sort by date descending
        calendar.sort(Comparator.comparing(UserWordCalendar::getDate).reversed());
        return BaseResponse.success(calendar);

    }


    /**
     * return format:
     * {
     *     "date": "2025-12-18",
     *     "dayOfWeek": "Wednesday",
     *     "wordLists": [
     *         {
     *             "listTitle": "List 1",
     *             "status": "0/1", // 0: the list was completed on that date; 1: to learn, not completed yet
     *             "listNum": 1,
     *             "wordsCount": 12
     *         }
     *     ]
     * }
     */
    public List<UserWordCalendar> groupByDateAndGroupNum(List<UserWordProgress> progresses, Date startDate, Date endDate){
        Date today = DateTimeUtils.getDateIgnoreTime();
//        Date start = DateTimeUtils.addDays(today, -3);
//        Date end = DateTimeUtils.addDays(today, 3);
        List<UserWordCalendar> calendar = new ArrayList<>();
        Map<Date, Map<Integer, List<UserWordProgress>>> grouped = new HashMap<>();
        // group by date and group num
        for (UserWordProgress p : progresses) {
            if(p.getReview1()!=null && !p.getReview1().before(startDate)) {// TODO >=
                Date date = p.getReview1();
                Integer groupNum = p.getGroupNum();
                grouped.putIfAbsent(date, new HashMap<>());
                grouped.get(date).putIfAbsent(groupNum, new ArrayList<>());
                grouped.get(date).get(groupNum).add(p);
            }
            if(p.getReview2()!=null && !p.getReview2().before(startDate)) {
                Date date = p.getReview2();
                Integer groupNum = p.getGroupNum();
                grouped.putIfAbsent(date, new HashMap<>());
                grouped.get(date).putIfAbsent(groupNum, new ArrayList<>());
                grouped.get(date).get(groupNum).add(p);
            }
            if(p.getReview3()!=null && !p.getReview3().before(startDate)) {
                Date date = p.getReview3();
                Integer groupNum = p.getGroupNum();
                grouped.putIfAbsent(date, new HashMap<>());
                grouped.get(date).putIfAbsent(groupNum, new ArrayList<>());
                grouped.get(date).get(groupNum).add(p);
            }
            if(p.getReview4()!=null && !p.getReview4().before(startDate)) {
                Date date = p.getReview4();
                Integer groupNum = p.getGroupNum();
                grouped.putIfAbsent(date, new HashMap<>());
                grouped.get(date).putIfAbsent(groupNum, new ArrayList<>());
                grouped.get(date).get(groupNum).add(p);
            }
            if(p.getReview5()!=null && !p.getReview5().before(startDate)) {
                Date date = p.getReview5();
                Integer groupNum = p.getGroupNum();
                grouped.putIfAbsent(date, new HashMap<>());
                grouped.get(date).putIfAbsent(groupNum, new ArrayList<>());
                grouped.get(date).get(groupNum).add(p);
            }
            if(p.getReview6()!=null && !p.getReview6().before(startDate)) {
                Date date = p.getReview6();
                Integer groupNum = p.getGroupNum();
                grouped.putIfAbsent(date, new HashMap<>());
                grouped.get(date).putIfAbsent(groupNum, new ArrayList<>());
                grouped.get(date).get(groupNum).add(p);
            }
            if(p.getReview7()!=null && !p.getReview7().before(startDate)) {
                Date date = p.getReview7();
                Integer groupNum = p.getGroupNum();
                grouped.putIfAbsent(date, new HashMap<>());
                grouped.get(date).putIfAbsent(groupNum, new ArrayList<>());
                grouped.get(date).get(groupNum).add(p);
            }

            if (endDate.before(today)){
                // show nothing about "next_review_at", user is looking at review history
            }else if (startDate.after(today)) {
                // user is viewing future tasks
                if (p.getNextReviewAt() != null && !p.getNextReviewAt().after(endDate)) {
                    Date date = p.getNextReviewAt();
                    Integer groupNum = p.getGroupNum();
                    grouped.putIfAbsent(date, new HashMap<>());
                    grouped.get(date).putIfAbsent(groupNum, new ArrayList<>());
                    grouped.get(date).get(groupNum).add(p);
                }
            }else {
                // today is included in the view
                if (p.getNextReviewAt() != null && p.getNextReviewAt().before(today)) {
                    // special case: if the word should be reviewed before today, put it in today's calendar plan
                    Integer groupNum = p.getGroupNum();
                    grouped.putIfAbsent(today, new HashMap<>());
                    grouped.get(today).putIfAbsent(groupNum, new ArrayList<>());
                    grouped.get(today).get(groupNum).add(p);
                } else if (p.getNextReviewAt() != null && !p.getNextReviewAt().after(endDate)) {
                    Date date = p.getNextReviewAt();
                    Integer groupNum = p.getGroupNum();
                    grouped.putIfAbsent(date, new HashMap<>());
                    grouped.get(date).putIfAbsent(groupNum, new ArrayList<>());
                    grouped.get(date).get(groupNum).add(p);
                }
            }
        }
        // convert to calendar and complete missing dates
        for (Date date: DateTimeUtils.getDatesBetween(startDate, endDate)){
            UserWordCalendar calendarItem = new UserWordCalendar();
            calendarItem.setDate(date);
            calendarItem.setDayOfWeek(DateTimeUtils.getDayOfWeek(date));
            calendarItem.setWordLists(new ArrayList<>());
            Map<Integer, List<UserWordProgress>> groupMap = grouped.get(date);
            calendar.add(calendarItem);
            if (groupMap==null){
                continue;
            }
            for (Map.Entry<Integer, List<UserWordProgress>> groupEntry : groupMap.entrySet()) {
                Integer groupNum = groupEntry.getKey();
                List<UserWordProgress> wordList = groupEntry.getValue();
                UserWordCalendar.CalendarList calendarWordList = new UserWordCalendar.CalendarList();
                calendarWordList.setListNum(groupNum);
//                calendarList.setWords(wordList);
                calendarWordList.setWordsCount(wordList.size());
                // if the next review date is the same as the date, set status to 1, otherwise set status to 0
                calendarWordList.setStatus(wordList.get(0).getNextReviewAt().after(date) ? "1" : "0");
                calendarWordList.setListTitle("List " + groupNum);
                calendarItem.getWordLists().add(calendarWordList);
            }
        }
        return calendar;
    }

}
