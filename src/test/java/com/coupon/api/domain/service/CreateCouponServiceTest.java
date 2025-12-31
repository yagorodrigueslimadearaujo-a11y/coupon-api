package com.coupon.api.domain.service;

import com.coupon.api.domain.Coupon;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

class CreateCouponServiceTest {

    private com.coupon.api.service.CreateCouponService createCouponService;

    @BeforeEach
    void setUp() {
        createCouponService = new com.coupon.api.service.CreateCouponService();
    }

    @Test
    void shouldCreateCouponSuccessfully() {
        String code = "PROMO10";
        String description = "Cupom teste";
        BigDecimal discountValue = BigDecimal.valueOf(10.0);
        LocalDate expirationDate = LocalDate.now().plusDays(10);
        boolean published = true;

        Coupon coupon = createCouponService.create(code, description, discountValue, expirationDate, published);

        assertThat(coupon).isNotNull();
        assertThat(coupon.getCode()).isEqualTo(code);
        assertThat(coupon.getDescription()).isEqualTo(description);
        assertThat(coupon.getDiscountValue()).isEqualByComparingTo(discountValue);
        assertThat(coupon.getExpirationDate()).isEqualTo(expirationDate);
        assertThat(coupon.isPublished()).isEqualTo(published);
    }
}
