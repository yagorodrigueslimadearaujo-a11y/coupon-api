package com.coupon.api.domain.model;

import com.coupon.api.domain.exception.CouponAlreadyDeletedException;
import com.coupon.api.domain.exception.CouponExpiredException;
import com.coupon.api.domain.exception.InvalidCouponCodeException;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "coupons")
public class Coupon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 6, unique = true)
    private String code;

    @Column(nullable = false)
    private String description;

    @Column(nullable = false)
    private BigDecimal discountValue;

    @Column(nullable = false)
    private LocalDate expirationDate;

    @Column(nullable = false)
    private boolean published;

    @Column(nullable = false)
    private boolean deleted = false;

    protected Coupon() {
    }

    public Coupon(String code, String description, BigDecimal discountValue, LocalDate expirationDate, boolean published) {
        validateCode(code);
        validateDiscount(discountValue);
        validateExpirationDate(expirationDate);

        this.code = normalizeCode(code);
        this.description = description;
        this.discountValue = discountValue;
        this.expirationDate = expirationDate;
        this.published = published;
        this.deleted = false;
    }

    private void validateCode(String code) {
        if (code == null || code.isBlank()) {
            throw new InvalidCouponCodeException("Código do cupom é obrigatório");
        }

        String normalized = normalizeCode(code);
        if (normalized.length() != 6) {
            throw new InvalidCouponCodeException("Código do cupom deve ter 6 caracteres após normalização");
        }
    }

    private void validateDiscount(BigDecimal discount) {
        if (discount == null || discount.compareTo(BigDecimal.valueOf(0.5)) < 0) {
            throw new IllegalArgumentException("Valor do desconto deve ser mínimo 0,5");
        }
    }

    private void validateExpirationDate(LocalDate expirationDate) {
        if (expirationDate == null || expirationDate.isBefore(LocalDate.now())) {
            throw new CouponExpiredException("Data de expiração não pode estar no passado");
        }
    }

    private String normalizeCode(String code) {
        return code.replaceAll("[^a-zA-Z0-9]", "").toUpperCase();
    }

    public void delete() {
        if (this.deleted) {
            throw new CouponAlreadyDeletedException("Cupom já foi deletado");
        }
        this.deleted = true;
    }

    public Long getId() {
        return id;
    }

    public String getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getDiscountValue() {
        return discountValue;
    }

    public LocalDate getExpirationDate() {
        return expirationDate;
    }

    public boolean isPublished() {
        return published;
    }

    public boolean isDeleted() {
        return deleted;
    }
}
