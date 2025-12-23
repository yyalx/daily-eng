package com.example.dailyeng.common;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Calendar;
import java.util.List;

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

    public static Date getDateIgnoreTime(){
        return getDateIgnoreTime(new Date());
    }

    public static Date getDateIgnoreTime(Date datetime){
        // get the date part of the give datetime
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(datetime);
        calendar.set(Calendar.HOUR_OF_DAY, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);
        return calendar.getTime();
    }

    public static String getDayOfWeek(Date date){
        if (date == null) {
            return null;
        }
        
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        
        int dayOfWeek = calendar.get(Calendar.DAY_OF_WEEK);

        return switch (dayOfWeek) {
            case Calendar.SUNDAY -> "Sunday";
            case Calendar.MONDAY -> "Monday";
            case Calendar.TUESDAY -> "Tuesday";
            case Calendar.WEDNESDAY -> "Wednesday";
            case Calendar.THURSDAY -> "Thursday";
            case Calendar.FRIDAY -> "Friday";
            case Calendar.SATURDAY -> "Saturday";
            default -> null;
        };
    }

    public static List<Date> getDatesBetween(Date startDate, Date endDate){
        List<Date> dates = new ArrayList<>();
        
        if (startDate == null || endDate == null) {
            return dates;
        }
        
        // Normalize dates to ignore time
        Date start = getDateIgnoreTime(startDate);
        Date end = getDateIgnoreTime(endDate);
        
        // If start is after end, return empty list
        if (start.after(end)) {
            return dates;
        }
        
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(start);
        
        // Add all dates from start to end (inclusive)
        while (!calendar.getTime().after(end)) {
            dates.add(calendar.getTime());
            calendar.add(Calendar.DATE, 1);
        }
        
        return dates;
    }

    /**
     * by default, format is "yyyy-MM-dd"
     */
    public static Date fromString(String dateString){
        try {
            return new SimpleDateFormat("yyyy-MM-dd").parse(dateString);
        } catch (Exception e) {
            return null;
        }
    }    
    /**
     * format is the format of the date string
     */
    public static Date fromString(String dateString, String format){
        try {
            return new SimpleDateFormat(format).parse(dateString);
        } catch (Exception e) {
            return null;
        }   
    }
}
