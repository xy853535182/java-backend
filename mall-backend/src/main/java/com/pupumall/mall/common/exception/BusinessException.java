package com.pupumall.mall.common.exception;

/**
 * 表示“请求能被系统理解，但业务规则不允许继续”。
 * 错误码供客户端稳定判断，message 用于展示或排查。
 */
public class BusinessException extends RuntimeException {

    private final String code;

    public BusinessException(String code, String message) {
        super(message);
        this.code = code;
    }

    public String getCode() {
        return code;
    }
}