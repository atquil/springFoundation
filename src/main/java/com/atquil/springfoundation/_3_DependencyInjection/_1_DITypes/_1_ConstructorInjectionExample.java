package com.atquil.springfoundation._3_DependencyInjection._1_DITypes;

/**
 * @author atquil
 */

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.extern.slf4j.Slf4j;
import lombok.RequiredArgsConstructor;

/**
 * Service layer bean managed by Spring.
 * - Automatically discovered via @Service annotation
 * - Injected into controller by Spring's IoC container
 */
@Slf4j
@Service
class PaymentService {
    public void pay(String orderId) {
        log.info("🔧 [PaymentService] Processing payment for order: {}", orderId);
    }
}

/**
 * All dependencies injected via constructor.
 * - Promotes immutability
 * - Enables fail-fast startup if dependencies are missing
 * - Aligns with Spring's IoC principle
 */
@Slf4j
@RestController
@RequiredArgsConstructor // Generates constructor for final fields
class _1_ConstructorInjectionExample {

    private final PaymentService paymentService;
    private static final String orderId = "123";

    @GetMapping("/constructor-injection")
    public String pay() {
        log.info("------------- Constructor Injection Started -------------");
        log.info("🚀 [ConstructorInjectionController] Received payment request for order: {}", orderId);
        paymentService.pay(orderId);
        log.info("✅ [ConstructorInjectionController] Payment processed for order: {}", orderId);
        log.info("------------- Constructor Injection Ended ---------------");
        return "✅ Payment processed for order: " + orderId;
    }
}
