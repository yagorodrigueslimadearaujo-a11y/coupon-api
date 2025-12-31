package com.coupon.api.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.FutureOrPresent;
import java.math.BigDecimal;
import java.time.LocalDate;

public record CreateCouponRequest(
        @NotBlank(message = "O código do cupom é obrigatório")
        String code,

        @NotBlank(message = "A descrição do cupom é obrigatória")
        String description,

        @NotNull(message = "O valor de desconto é obrigatório")
        BigDecimal discountValue,

        @NotNull(message = "A data de expiração é obrigatória")
        @FutureOrPresent(message = "A data de expiração deve ser hoje ou no futuro")
        LocalDate expirationDate,

        boolean published
) {}
