package com.atquil.springfoundation._8_validation;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * @author atquil
 */
@Slf4j
@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    @PostMapping
    public ResponseEntity<String> processPayment(@RequestBody @Valid PaymentRequestDto paymentRequest) {
        // This code ONLY runs if the PaymentRequest is valid.
        log.info("Processing payment for card: {}", paymentRequest.getCardNumber());
        String transactionId = process(paymentRequest);
        return ResponseEntity.ok("Payment successful. Transaction ID: " + transactionId);
    }

    public String process(PaymentRequestDto request) {
        // Simulate payment processing logic
        // This is only called if validation passed
        log.info("Charging {} {} to card ending in {}",
                request.getAmount(),
                request.getCurrency(),
                request.getCardNumber().substring(12));

        // Simulate a successful transaction
        String transactionId = "TXN_" + UUID.randomUUID();
        // Save to database, call payment gateway, etc.
        return transactionId;
    }
}


@RestControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error -> {
            String fieldName = error.getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });
        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }
}
