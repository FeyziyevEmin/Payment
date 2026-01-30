package org.example.task22.repository;

import org.example.task22.model.Payment;
import org.springframework.jdbc.core.JdbcTemplate;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class PaymentRepository {
    private final JdbcTemplate jdbcTemplate;

    public PaymentRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Long createPayment(Long id, Long userId, BigDecimal amount, String status) {
        jdbcTemplate.update(
                "INSERT INTO payments VALUES (?, ?, ?, ?, ?)",
                id, userId, amount, status, LocalDateTime.now()
        );
        return id;
    }
    public void updateStatus(Long paymentId, String status) {
        jdbcTemplate.update(
                "UPDATE payments SET status = ? WHERE id = ?",
                status, paymentId
        );
    }
    public List<Payment> findAll() {
        return jdbcTemplate.query(
                "SELECT * FROM payments ORDER BY created_at DESC",
                new PaymentRowMapper()
        );
    }
    public List<Payment> findByUserId(Long userId) {
        return jdbcTemplate.query(
                "SELECT * FROM payments WHERE user_id = ? ORDER BY created_at DESC",
                
                
                new PaymentRowMapper(), userId
        );
    }
    public Payment findById(Long paymentId) {
        return jdbcTemplate.query(
                "SELECT * FROM payments WHERE id = ?",
                new PaymentRowMapper(), paymentId
        ).stream().findFirst().orElse(null);
    }
}
