package com.pupumall.mall.product;

import com.pupumall.mall.common.api.ApiResponse;
import com.pupumall.mall.product.dto.ProductValidationRequest;
import com.pupumall.mall.product.dto.ProductValidationResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/products")
public class ProductValidationController {

    @PostMapping("/validation-demo")
    public ApiResponse<ProductValidationResponse> validateProduct(
            @Valid @RequestBody ProductValidationRequest request) {
        // 能执行到这里，说明请求体已经完成 JSON 转换并通过全部校验。
        ProductValidationResponse response = new ProductValidationResponse(
                request.name(),
                request.priceInCents(),
                request.stock(),
                "PASSED"
        );
        return ApiResponse.success(response);
    }
}