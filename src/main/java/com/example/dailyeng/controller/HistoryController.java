package com.example.dailyeng.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/history")
public class HistoryController {

    @GetMapping("")
    public List<String> history() {
        List<String> list = new ArrayList<>();
        return list;
    }
}
