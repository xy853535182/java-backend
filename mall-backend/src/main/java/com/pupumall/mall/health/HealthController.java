package com.pupumall.mall.health;

import com.pupumall.mall.common.api.ApiResponse;
import com.pupumall.mall.common.exception.BusinessException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

    @GetMapping("/api/health")
    public ApiResponse<HealthResponse> health() {
        // 外层协议固定，真正的健康数据放在 data 中。
        return ApiResponse.success(new HealthResponse("UP"));
    }

    @GetMapping("/api/health/failure-demo")
    public ApiResponse<Void> failureDemo() {
        // 只负责表达业务失败，不在 Controller 中手工拼 JSON。
        throw new BusinessException(
                "HEALTH_CHECK_FAILED",
                "健康检查失败演示"
        );
    }
}