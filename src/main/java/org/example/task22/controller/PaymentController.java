package org.example.task22.controller;

import org.example.task22.dto.PaymentRequestDto;
import org.example.task22.dto.PaymentResponseDto;
import org.example.task22.exception.PaymentNotFoundException;
import org.example.task22.exception.UserNotFoundException;
import org.example.task22.model.Payment;
import org.example.task22.repository.PaymentRepository;
import org.example.task22.repository.UserRepository;
import org.example.task22.service.PaymentService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

public class PaymentController {

    private final PaymentService paymentService;
    private final PaymentRepository paymentRepository;
    private final UserRepository userRepository;

    public PaymentController(PaymentService paymentService, PaymentRepository paymentRepository, UserRepository userRepository) {
        this.paymentService = paymentService;
        this.paymentRepository = paymentRepository;
        this.userRepository = userRepository;
    }

    @PostMapping
    public PaymentResponseDto create(@RequestBody PaymentRequestDto dto) {
        return paymentService.createPayment(dto);
    }
    @GetMapping
    public List<Payment> getAll() {
        return paymentRepository.findAll();
    }

    @GetMapping("/user/{userId}")
    public List<Payment> getByUser(@PathVariable Long userId) {
        if (!userRepository.exists(userId)) {
            throw new UserNotFoundException();
        }
        return paymentRepository.findByUserId(userId);
    }
    @GetMapping("/{paymentId}")
    public Payment getById(@PathVariable Long paymentId) {
        Payment payment = paymentRepository.findById(paymentId);
        if (payment == null) {
            throw new PaymentNotFoundException();
        }
        return payment;
    }
}
