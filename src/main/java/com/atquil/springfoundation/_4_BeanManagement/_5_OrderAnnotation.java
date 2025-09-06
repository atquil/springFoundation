package com.atquil.springfoundation._4_BeanManagement;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * @author atquil
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class _5_OrderAnnotation implements CommandLineRunner{

    private final List<NotificationService> services;
    @Override
    public void run(String... args) throws Exception {
        log.info("-----------@Order -----------");
        log.info("🚀 Sending notifications in @Order sequence:");
        services.forEach(s -> s.sendNotification("Hello World"));
    }
}
// High-priority critical notifications
@Component
@Order(1)
@Slf4j
class EmailNotification implements NotificationService {

    @Override
    public void sendNotification(String message) {
        log.info("📧 [PRIORITY 1] Email sent: {}", message);
    }
}

// Medium-priority notifications
@Component
@Order(3)
@Slf4j
class SMSNotification implements NotificationService {

    @Override
    public void sendNotification(String message) {
        log.info("📱 [PRIORITY 3] SMS sent: {}", message);
    }
}

// Low-priority notifications
@Component
@Order(2)
@Slf4j
class PushNotification implements NotificationService {

    @Override
    public void sendNotification(String message) {
        log.info("🔔 [PRIORITY 2] Push notification sent: {}", message);
    }
}

// Base interface
interface NotificationService {
    void sendNotification(String message);
}
