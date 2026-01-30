package org.example.task23.repository;

import org.example.task23.dto.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public abstract class PaymentRepository implements JpaRepository<Payment, Long> {
    List<Payment> findAllByOrderByCreatedAtDesc() {
        return null;
    }

    List<Payment> findByUserIdOrderByCreatedAtDesc(Long userId) {
        return null;
    }
}
