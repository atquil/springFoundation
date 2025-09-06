package com.atquil.springfoundation._3_DependencyInjection._1_DITypes;

/**
 * @author atquil
 */

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


/**
 * Note:
 * - Field Injection uses @Autowired directly on the field.
 * - It's concise but less testable and discouraged for mandatory dependencies.
 */
@Slf4j
@RestController
public class _3_FieldInjectionExample {

    @Autowired
    private LoggingService loggingService;

    @GetMapping("/field-injection")
    public String logMessage() {
        log.info("------------- Field Injection Started -------------");
        String message = "Field injection test";
        log.info("[FieldInjectionExample] Logging message...");
        loggingService.log(message);
        log.info("✅ [FieldInjectionExample] Message logged successfully");
        log.info("------------- Field Injection Ended ---------------");
        return "✅ Logged message: " + message;
    }
}

@Slf4j
@Service
class LoggingService {
    public void log(String data) {
        log.info("[LoggingService] Logged data: {}", data);
    }
}