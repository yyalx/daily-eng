package com.example.dailyeng.controller.vo;

import java.util.HashMap;
import java.util.Map;

//@Data
public class TransReqVo {
    private String query;
    private String from;
    private String to;
    private String vocabId;

    public Map<String, String[]> getReqPayloadToNetcloud() {
        return new HashMap<>() {{
            put("q", new String[]{getQuery()});
            put("from", new String[]{getFrom()==null?"auto":getFrom()});
            put("to", new String[]{getTo()==null?"auto":getTo()});
            if (getVocabId() != null) {
                put("vocabId", new String[]{getVocabId()});
            }
        }};
    }

    public String getQuery() {
        return query;
    }

    public void setQuery(String query) {
        this.query = query;
    }

    public String getFrom() {
        return from;
    }

    public void setFrom(String from) {
        this.from = from;
    }

    public String getTo() {
        return to;
    }

    public void setTo(String to) {
        this.to = to;
    }

    public String getVocabId() {
        return vocabId;
    }

    public void setVocabId(String vocabId) {
        this.vocabId = vocabId;
    }
}
