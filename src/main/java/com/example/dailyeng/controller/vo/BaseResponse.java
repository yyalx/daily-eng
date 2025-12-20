package com.example.dailyeng.controller.vo;

public class BaseResponse<T> {
    private int code;
    private String msg;
    private T data;
    private BaseResponse(int code, String msg, T data) {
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

    public static <T> BaseResponse<T> success() {
        return new BaseResponse<T>(200);
    }
    public static <T> BaseResponse<T> success(T data) {
        return new BaseResponse<T>(200, "success", data);
    }
//    public static BaseResponse success(String msg) {
//        return new BaseResponse(200, msg);
//    }
    public static <T> BaseResponse<T> success(String msg, T data) {
        return new BaseResponse<T>(200, msg, data);
    }

    public static <T> BaseResponse<T> error() {
        return new BaseResponse<T>(500, "error");
    }
    public static <T> BaseResponse<T> error(int code){
        return new BaseResponse<T>(code, "error");
    }
    public static <T> BaseResponse<T> error(String msg) {
        return new BaseResponse<T>(500, msg);
    }
    public static <T> BaseResponse<T> error(int code, String msg) {
        return new BaseResponse<T>(code, msg);
    }
    public static <T> BaseResponse<T> error(int code, String msg, T data) {
        return new BaseResponse<T>(code, msg, data);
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

    public void setData(T data) {
        this.data = data;
    }
}
