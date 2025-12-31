package com.coupon.api.domain.model;

import com.coupon.api.domain.exception.CouponAlreadyDeletedException;
import com.coupon.api.domain.exception.CouponExpiredException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class CouponTest {

    @Test
    void shouldCreateCouponSuccessfully() {
        Coupon coupon = new Coupon(
                "PROMO1",
                "Cupom de teste",
                BigDecimal.valueOf(10),
                LocalDate.now().plusDays(10),
                true
        );

        assertNotNull(coupon);
        assertEquals("PROMO1", coupon.getCode());
        assertEquals("Cupom de teste", coupon.getDescription());
        assertEquals(BigDecimal.valueOf(10), coupon.getDiscountValue());
        assertTrue(coupon.isPublished());
        assertFalse(coupon.isDeleted());
    }

    @Test
    void shouldThrowExceptionWhenExpirationDateIsInPast() {
        assertThrows(
                CouponExpiredException.class,
                () -> new Coupon(
                        "PROMO2",
                        "Cupom vencido",
                        BigDecimal.valueOf(5),
                        LocalDate.now().minusDays(1),
                        true
                )
        );
    }

    @Test
    void shouldMarkCouponAsDeleted() {
        Coupon coupon = new Coupon(
                "PROMO3",
                "Cupom deletável",
                BigDecimal.valueOf(15),
                LocalDate.now().plusDays(5),
                true
        );

        coupon.delete();

        assertTrue(coupon.isDeleted());
    }

    @Test
    void shouldNotAllowDeletingCouponTwice() {
        Coupon coupon = new Coupon(
                "PROMO4",
                "Cupom duplo delete",
                BigDecimal.valueOf(20),
                LocalDate.now().plusDays(5),
                true
        );

        coupon.delete();

        assertThrows(
                CouponAlreadyDeletedException.class,
                coupon::delete
        );
    }

    @Test
    void shouldNotAllowDiscountLowerThanMinimum() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Coupon(
                        "PROMO5",
                        "Desconto inválido",
                        BigDecimal.valueOf(0.1),
                        LocalDate.now().plusDays(5),
                        true
                )
        );
    }
}