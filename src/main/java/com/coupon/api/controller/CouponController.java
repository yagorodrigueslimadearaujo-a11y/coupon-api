package com.coupon.api.controller;

import com.coupon.api.domain.Coupon;
import com.coupon.api.dto.request.CreateCouponRequest;
import com.coupon.api.dto.response.CouponResponse;
import com.coupon.api.service.CreateCouponService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/coupons")
public class CouponController {

    private final CreateCouponService createCouponService;

    public CouponController(CreateCouponService createCouponService) {
        this.createCouponService = createCouponService;
    }

    @PostMapping
    public ResponseEntity<CouponResponse> createCoupon(@Valid @RequestBody CreateCouponRequest request) {
        Coupon coupon = createCouponService.create(
                request.code(),
                request.description(),
                request.discountValue(),
                request.expirationDate(),
                request.published()
        );

        CouponResponse response = new CouponResponse(
                coupon.getId(),
                coupon.getCode(),
                coupon.getDescription(),
                coupon.getDiscountValue(),
                coupon.getExpirationDate(),
                coupon.isPublished()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
