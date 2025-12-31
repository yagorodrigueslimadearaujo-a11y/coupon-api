package com.coupon.api.service;

import com.coupon.api.domain.model.Coupon;
import com.coupon.api.domain.repository.CouponRepository;
import org.springframework.stereotype.Service;

@Service
public class DeleteCouponService {

    private final CouponRepository couponRepository;

    public DeleteCouponService(CouponRepository couponRepository) {
        this.couponRepository = couponRepository;
    }

    public void delete(Long id) {
        Coupon coupon = couponRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new IllegalArgumentException("Cupom não encontrado"));

        coupon.delete();

        couponRepository.save(coupon);
    }
}
