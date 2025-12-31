package com.coupon.api.domain.repository;

import com.coupon.api.domain.model.Coupon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CouponRepository extends JpaRepository<Coupon, Long> {

    // Encontrar cupom ativo (não deletado) pelo ID
    Optional<Coupon> findByIdAndDeletedFalse(Long id);

    // Encontrar cupom ativo pelo código
    Optional<Coupon> findByCodeAndDeletedFalse(String code);
}
