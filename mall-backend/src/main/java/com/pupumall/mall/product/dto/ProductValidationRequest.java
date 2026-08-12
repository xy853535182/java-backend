package com.pupumall.mall.product.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

/**
 * 只描述客户端可以提交的商品字段，不负责数据库存储。
 */
public record ProductValidationRequest(
        @NotBlank(message = "商品名称不能为空")
        @Size(max = 100, message = "商品名称不能超过 100 个字符")
        String name,

        @NotNull(message = "商品价格不能为空")
        @Positive(message = "商品价格必须大于 0")
        Long priceInCents,

        @NotNull(message = "商品库存不能为空")
        @PositiveOrZero(message = "商品库存不能小于 0")
        Integer stock
) {
}