package com.example.dailyeng.vo;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.HashMap;
import java.util.Map;

@Data
@Getter
@Setter
public class TransReqVo {
    public String q;
    public String from;
    public String to;
    public String vocabId;

    public Map<String, String[]> getReqPayloadToNetcloud() {
        return new HashMap<>() {{
            put("q", new String[]{q});
            put("from", new String[]{from==null?"auto":from});
            put("to", new String[]{to==null?"auto":to});
            if (vocabId != null) {
                put("vocabId", new String[]{vocabId});
            }
        }};
    }


}
