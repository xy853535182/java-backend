package com.pupumall.mall.common.api;

/**
 * 所有接口共用的外层 JSON 协议。
 * T 表示 data 字段的具体类型，例如 HealthResponse。
 */
public record ApiResponse<T>(String code, String message, T data) {

    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>("SUCCESS", "请求成功", data);
    }

    public static ApiResponse<Void> failure(String code, String message) {
        return new ApiResponse<>(code, message, null);
    }
}