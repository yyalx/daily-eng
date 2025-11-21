package com.example.dailyeng.controller;

import com.example.dailyeng.utils.AuthV3Util;
import com.example.dailyeng.utils.HttpUtils;
import com.example.dailyeng.vo.TransReqVo;
import org.springframework.web.bind.annotation.*;

import java.nio.charset.StandardCharsets;
import java.security.NoSuchAlgorithmException;
import java.util.Map;

@RestController
@RequestMapping("/api/translate")
public class TranslateController {

    @PostMapping("")
    public String translate(@RequestBody TransReqVo transReqVo) throws NoSuchAlgorithmException {
        Map<String, String[]> params = transReqVo.getReqPayloadToNetcloud();
        AuthV3Util.addAuthParams("1e8d123a7f408463", "8hlQZ0CX9vuaZJkReNSSeF7PHLZJPrNv", params);
        // 请求api服务
        byte[] result = HttpUtils.doPost("https://openapi.youdao.com/api", null, params, "application/json");
        // 打印返回结果
        if (result != null) {
            // automatically add to history

            return new String(result, StandardCharsets.UTF_8);
        }
        return "failed";
    }
}