package com.isaguler.sb4_grpc_server.repository;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DiscountRepository {

    public record Discount(Long id, Long bookId, BigDecimal discountAmount) {
    }

    public Discount findByBookId(Long bookId) {
        return new Discount(1L, bookId, BigDecimal.valueOf(5));
    }

}


