package com.example.dailyeng.controller;

import com.example.dailyeng.controller.vo.BaseResponse;
import com.example.dailyeng.mapper.UserWordProgressMapper;
import com.example.dailyeng.model.UserWordProgress;
import com.example.dailyeng.service.TranslateService;
import com.example.dailyeng.service.YdTransResponse;
import com.example.dailyeng.utils.AuthV3Util;
import com.example.dailyeng.utils.HttpUtils;
import com.example.dailyeng.controller.vo.TransReqVo;
import com.google.gson.Gson;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.nio.charset.StandardCharsets;
import java.security.NoSuchAlgorithmException;
import java.util.Map;

@RestController
@RequestMapping("/api/translate")
public class TranslateController {

    @Resource
    private TranslateService translateService;

    @PostMapping("")
    public BaseResponse translate(@RequestHeader("userId") Long userId, @RequestBody TransReqVo transReqVo) throws NoSuchAlgorithmException {
        if (StringUtils.isBlank(transReqVo.getQuery())) {
            return BaseResponse.error(400, "query should not be empty");
        }
        if (userId == null) {
            return BaseResponse.error(400, "username should not be empty");
        }
        return translateService.translate(userId, transReqVo);
    }
}