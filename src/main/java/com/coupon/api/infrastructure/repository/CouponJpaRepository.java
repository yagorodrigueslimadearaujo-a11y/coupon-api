package com.coupon.api.infrastructure.repository;

import com.coupon.api.domain.model.Coupon;
import com.coupon.api.domain.repository.CouponRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CouponJpaRepository
        extends JpaRepository<Coupon, Long>, CouponRepository{
}
