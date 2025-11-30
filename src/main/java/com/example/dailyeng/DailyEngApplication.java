package com.example.dailyeng;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.example.dailyeng.mapper")
public class DailyEngApplication {

    public static void main(String[] args) {
        SpringApplication.run(DailyEngApplication.class, args);
    }

}
