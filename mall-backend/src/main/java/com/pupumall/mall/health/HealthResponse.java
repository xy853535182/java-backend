package com.pupumall.mall.health;

// record 只负责表达响应数据；Spring Web 会把 status 转换为 JSON 字段。
public record HealthResponse(String status) {
}