package com.pupumall.mall.product;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class ProductValidationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldAcceptValidProductParameters() throws Exception {
        mockMvc.perform(post("/api/products/validation-demo")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "name": "Java 入门书",
                                  "priceInCents": 9900,
                                  "stock": 10
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value("SUCCESS"))
                .andExpect(jsonPath("$.data.name").value("Java 入门书"))
                .andExpect(jsonPath("$.data.priceInCents").value(9900))
                .andExpect(jsonPath("$.data.stock").value(10))
                .andExpect(jsonPath("$.data.validationStatus").value("PASSED"));
    }

    @Test
    void shouldRejectBlankProductName() throws Exception {
        mockMvc.perform(post("/api/products/validation-demo")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "name": " ",
                                  "priceInCents": 9900,
                                  "stock": 10
                                }
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("VALIDATION_FAILED"))
                .andExpect(jsonPath("$.message").value("name: 商品名称不能为空"))
                .andExpect(jsonPath("$.data").doesNotExist());
    }
}