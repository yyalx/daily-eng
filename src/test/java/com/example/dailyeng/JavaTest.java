package com.example.dailyeng;

import java.util.Date;

public class JavaTest {
    public static void main(String[] args) {
        Date date = new Date();
        System.out.printf(String.valueOf(date.before(date)));
    }
}
