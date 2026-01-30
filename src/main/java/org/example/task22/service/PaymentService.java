package org.example.task22.service;

import org.example.task22.dto.PaymentRequestDto;
import org.example.task22.dto.PaymentResponseDto;
import org.example.task22.exception.InsufficientBalanceException;
import org.example.task22.exception.UserNotFoundException;
import org.example.task22.repository.PaymentRepository;
import org.example.task22.repository.UserRepository;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

public class PaymentService {
    private final UserRepository userRepository;
    private final PaymentRepository paymentRepository;

    public PaymentService(UserRepository userRepository, PaymentRepository paymentRepository) {
        this.userRepository = userRepository;
        this.paymentRepository = paymentRepository;
    }

    @Transactional
    public PaymentResponseDto createPayment(PaymentRequestDto dto) {
        if (!userRepository.exists(dto.getUserId())) {
            throw new UserNotFoundException();
        }

        BigDecimal balance = userRepository.getBalance(dto.getUserId());
        BigDecimal newBalance = balance.subtract(dto.getAmount());

        Long paymentId = System.currentTimeMillis();

        paymentRepository.createPayment(paymentId, dto.getUserId(), dto.getAmount(), "PENDING");

        if (newBalance.compareTo(BigDecimal.ZERO) < 0) {
            throw new InsufficientBalanceException();
        }

        userRepository.updateBalance(dto.getUserId(), newBalance);
        paymentRepository.updateStatus(paymentId, "SUCCESS");

        PaymentResponseDto response = new PaymentResponseDto();
        response.setPaymentId(paymentId);
        response.setStatus("SUCCESS");
        response.setBalance(newBalance);
        return response;
    }
}
