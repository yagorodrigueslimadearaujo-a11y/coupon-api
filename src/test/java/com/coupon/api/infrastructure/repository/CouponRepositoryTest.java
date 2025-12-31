package com.coupon.api.infrastructure.repository;

import com.coupon.api.domain.model.Coupon;
import com.coupon.api.domain.repository.CouponRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
public class CouponRepositoryTest {

    @Autowired
    private CouponRepository couponRepository;

    private Coupon coupon;

    @BeforeEach
    void setUp() {
        coupon = new Coupon(
                "PROMO1",
                "Cupom de teste",
                BigDecimal.valueOf(10),
                LocalDate.now().plusDays(10),
                true
        );
        couponRepository.save(coupon);
    }

    @Test
    void shouldFindCouponByIdWhenNotDeleted() {
        Optional<Coupon> found = couponRepository.findByIdAndDeletedFalse(coupon.getId());
        assertTrue(found.isPresent());
        assertEquals(coupon.getCode(), found.get().getCode());
    }

    @Test
    void shouldNotFindCouponByIdIfDeleted() {
        coupon.delete();
        couponRepository.save(coupon);

        Optional<Coupon> found = couponRepository.findByIdAndDeletedFalse(coupon.getId());
        assertFalse(found.isPresent());
    }

    @Test
    void shouldFindCouponByCodeWhenNotDeleted() {
        Optional<Coupon> found = couponRepository.findByCodeAndDeletedFalse("PROMO1");
        assertTrue(found.isPresent());
        assertEquals(coupon.getId(), found.get().getId());
    }

    @Test
    void shouldNotFindCouponByCodeIfDeleted() {
        coupon.delete();
        couponRepository.save(coupon);

        Optional<Coupon> found = couponRepository.findByCodeAndDeletedFalse("PROMO1");
        assertFalse(found.isPresent());
    }
}
