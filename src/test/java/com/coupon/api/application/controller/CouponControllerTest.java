package com.coupon.api.application.controller;

import com.coupon.api.controller.CouponController;
import com.coupon.api.domain.Coupon;
import com.coupon.api.service.CreateCouponService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CouponController.class)
class CouponControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CreateCouponService createCouponService;

    @Test
    void shouldCreateCoupon() throws Exception {
        String requestBody = """
                {
                    "code": "PROMO10",
                    "description": "Cupom teste",
                    "discountValue": 10,
                    "expirationDate": "%s",
                    "published": true
                }
                """.formatted(LocalDate.now().plusDays(10));

        when(createCouponService.create(
                anyString(),
                anyString(),
                any(BigDecimal.class),
                any(LocalDate.class),
                anyBoolean()
        )).thenAnswer(invocation -> new Coupon(
                invocation.getArgument(0),
                invocation.getArgument(1),
                invocation.getArgument(2),
                invocation.getArgument(3),
                invocation.getArgument(4)
        ));

        mockMvc.perform(post("/coupons")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.code").value("PROMO10"))
                .andExpect(jsonPath("$.description").value("Cupom teste"))
                .andExpect(jsonPath("$.discountValue").value(10))
                .andExpect(jsonPath("$.published").value(true));
    }
}
