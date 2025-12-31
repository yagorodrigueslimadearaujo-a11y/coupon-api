package com.coupon.api.domain.exception;

public class InvalidCouponCodeException extends RuntimeException {
    public InvalidCouponCodeException() {
        super();
    }

    public InvalidCouponCodeException(String message) {
        super(message);
    }
}
