package com.coupon.api.service;

import com.coupon.api.domain.Coupon;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;

@Service
public class CreateCouponService {

    public Coupon create(String code, String description, BigDecimal discountValue, LocalDate expirationDate, boolean published) {
        return new Coupon(code, description, discountValue, expirationDate, published);
    }
}