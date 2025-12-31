package com.coupon.api.domain.exception;

public class CouponExpiredException extends RuntimeException {
    public CouponExpiredException() {
        super();
    }

    public CouponExpiredException(String message) {
        super(message);
    }
}
