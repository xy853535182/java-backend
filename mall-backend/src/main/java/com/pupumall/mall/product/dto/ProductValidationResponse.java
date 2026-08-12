package com.pupumall.mall.product.dto;

/**
 * 回显通过校验的数据，证明 Controller 只接收到合法请求。
 */
public record ProductValidationResponse(
        String name,
        Long priceInCents,
        Integer stock,
        String validationStatus
) {
}