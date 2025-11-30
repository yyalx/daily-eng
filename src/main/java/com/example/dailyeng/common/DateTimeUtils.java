package com.example.dailyeng.common;

import java.util.Date;
import java.util.Calendar;

public class DateTimeUtils {

    public static Date addDays(Date date, int days) {
        if (date == null) {
            return null;
        }

        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(Calendar.DATE, days);
        return calendar.getTime();
    }
}
