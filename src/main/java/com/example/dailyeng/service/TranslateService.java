package com.example.dailyeng.service;

import com.example.dailyeng.common.DateTimeUtils;
import com.example.dailyeng.controller.vo.BaseResponse;
import com.example.dailyeng.controller.vo.TransReqVo;
import com.example.dailyeng.mapper.UserMapper;
import com.example.dailyeng.mapper.UserWordProgressMapper;
import com.example.dailyeng.mapper.WordMapper;
import com.example.dailyeng.model.UserWordProgress;
import com.example.dailyeng.model.Users;
import com.example.dailyeng.model.Words;
import com.example.dailyeng.utils.AuthV3Util;
import com.example.dailyeng.utils.HttpUtils;
import com.google.gson.Gson;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.Map;

@Slf4j
@Service
public class TranslateService {

    @Resource
    private UserMapper userMapper;

    @Resource
    private WordMapper wordMapper;

    @Resource
    private UserWordProgressMapper userWordProgressMapper;

    @Value("${yd.translate.appkey}")
    private String appkey;
    @Value("${yd.translate.appsecret}")
    private String appsecret;
    @Value("${yd.translate.url}")
    private String url;

    public BaseResponse<YdTransResponse> translate(Long userId, TransReqVo transReqVo) {
        try {
            Map<String, String[]> params = transReqVo.getReqPayloadToNetcloud();
            AuthV3Util.addAuthParams(appkey, appsecret, params);
            // 请求api服务
            byte[] result = HttpUtils.doPost(url, null, params, "application/json");
            // 打印返回结果
            if (result != null) {
                String resultStr = new String(result, StandardCharsets.UTF_8);
                YdTransResponse ydTransResponse = new Gson().fromJson(resultStr, YdTransResponse.class);
                // automatically add to history
                if (transReqVo.getQuery().trim().split(" ").length < 3) {

                    // save this word if it's never appeared
                    String word = ydTransResponse.getL().startsWith("en") ? ydTransResponse.getQuery() : ydTransResponse.getTranslation()[0];
                    String translation = ydTransResponse.getL().startsWith("en") ? ydTransResponse.getTranslation()[0] : ydTransResponse.getQuery();
                    Words words = wordMapper.selectByWord(word);
                    if (words == null) {
                        wordMapper.insert(new Words(word, translation));
                    }
                    Words savedWord = wordMapper.selectByWord(word);

                    // save or reset the user-word progress
                    UserWordProgress userWordProgress = userWordProgressMapper.getByUserIdAndWordId(userId, savedWord.getId());
                    boolean newList = userWordProgressMapper.countByCreatedAt(DateTimeUtils.getDateIgnoreTime(), userId) == 0;
                    Integer maxGroupNum = userWordProgressMapper.getMaxGroupNum(userId);
                    if (maxGroupNum==null) maxGroupNum = 0;
                    if (userWordProgress == null) {
                        userWordProgress = new UserWordProgress(userId, savedWord.getId());
                        if (newList){
                            userWordProgress.setGroupNum(maxGroupNum+1);
                        }else {
                            userWordProgress.setGroupNum(maxGroupNum);
                        }
                        userWordProgressMapper.insert(userWordProgress);
                    }else {
                        userWordProgress.reset();
                        if (newList){
                            userWordProgress.setGroupNum(maxGroupNum+1);
                        }else {
                            userWordProgress.setGroupNum(maxGroupNum);
                        }
                        userWordProgressMapper.updateById(userWordProgress);
                    }
                }
                return BaseResponse.success(ydTransResponse);
            }else {
                return BaseResponse.error("unable to get response from yd");
            }
        }catch (Exception e){
//            log.error(e.getMessage());
            e.printStackTrace();
            return BaseResponse.error(e.getMessage());
        }
    }
}
