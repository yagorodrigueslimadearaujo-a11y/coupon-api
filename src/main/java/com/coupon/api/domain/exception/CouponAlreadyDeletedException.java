package com.coupon.api.domain.exception;

public class CouponAlreadyDeletedException extends RuntimeException {
    public CouponAlreadyDeletedException() {
        super();
    }

    public CouponAlreadyDeletedException(String message) {
        super(message);
    }
}
