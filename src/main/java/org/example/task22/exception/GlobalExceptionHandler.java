package org.example.task22.exception;

import org.example.task22.dto.ErrorResponseDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;


public class GlobalExceptionHandler {
    @ExceptionHandler(InsufficientBalanceException.class)
    public ResponseEntity<ErrorResponseDto> handleBalance() {
        return ResponseEntity.badRequest().body(
                new ErrorResponseDto("INSUFFICIENT_BALANCE", "User balance is not enough")
        );
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleUser() {
        return ResponseEntity.badRequest().body(
                new ErrorResponseDto("USER_NOT_FOUND", "User not found")
        );
    }

    @ExceptionHandler(PaymentNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handlePayment() {
        return ResponseEntity.status(404).body(
                new ErrorResponseDto("PAYMENT_NOT_FOUND", "Payment not found")
        );
    }
}

