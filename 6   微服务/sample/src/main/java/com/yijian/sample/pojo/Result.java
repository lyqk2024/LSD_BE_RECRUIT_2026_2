package com.yijian.sample.pojo;

import lombok.Data;

@Data
public class Result<T> {
    private Integer code;
    private String message;
    private T data;

    public static <T> Result<T> success(T data) {
        Result<T> res = new Result<>();
        res.code = 200;
        res.message = "success";
        res.data = data;
        return res;
    }

    public static <T> Result<T> error(String message) {
        Result<T> res = new Result<>();
        res.code = 500;
        res.message = message;
        return res;
    }
}