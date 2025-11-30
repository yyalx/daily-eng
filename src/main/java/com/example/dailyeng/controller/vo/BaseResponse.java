package com.example.dailyeng.controller.vo;

public class BaseResponse {
    private int code;
    private String msg;
    private Object data;
    private BaseResponse(int code, String msg, Object data) {
        this.code = code;
        this.msg = msg;
        this.data = data;
    }
    private BaseResponse(int code, String msg) {
        this.code = code;
        this.msg = msg;
    }
    private BaseResponse(int code) {
        this.code = code;
    }

    public static BaseResponse success() {
        return new BaseResponse(200);
    }
    public static BaseResponse success(Object data) {
        return new BaseResponse(200, "success", data);
    }
    public static BaseResponse success(String msg) {
        return new BaseResponse(200, msg);
    }
    public static BaseResponse success(String msg, Object data) {
        return new BaseResponse(200, msg, data);
    }

    public static BaseResponse error() {
        return new BaseResponse(500, "error");
    }
    public static BaseResponse error(int code){
        return new BaseResponse(code, "error");
    }
    public static BaseResponse error(String msg) {
        return new BaseResponse(500, msg);
    }
    public static BaseResponse error(int code, String msg) {
        return new BaseResponse(code, msg);
    }
    public static BaseResponse error(int code, String msg, Object data) {
        return new BaseResponse(code, msg, data);
    }


    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public Object getData() {
        return data;
    }

    public void setData(Object data) {
        this.data = data;
    }
}
