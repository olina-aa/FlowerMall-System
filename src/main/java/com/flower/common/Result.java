package com.flower.common;

/**
 * 通用返回结果封装
 * 所有接口统一使用该类返回，方便前端处理
 */
public class Result<T> {
    // 响应码：200成功，500失败
    private int code;
    // 响应消息
    private String msg;
    // 响应数据
    private T data;

    public Result() {}

    public Result(int code, String msg, T data) {
        this.code = code;
        this.msg = msg;
        this.data = data;
    }

    // 成功返回
    public static <T> Result<T> success(T data) {
        return new Result<>(200, "操作成功", data);
    }

    // 失败返回
    public static <T> Result<T> fail(String msg) {
        return new Result<>(500, msg, null);
    }

    // getter & setter
    public int getCode() { return code; }
    public void setCode(int code) { this.code = code; }
    public String getMsg() { return msg; }
    public void setMsg(String msg) { this.msg = msg; }
    public T getData() { return data; }
    public void setData(T data) { this.data = data; }
}