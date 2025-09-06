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
 * - Setter Injection is a special case of Method Injection where the injected method is a setter.
 * - Method Injection means any method annotated with @Autowired can receive dependencies.
 */
@Slf4j
@RestController
public class _2_SetterInjectionExample {

    private NotificationService notificationService;
    private EmailService emailService;

    // Setter Injection: dependency injected via a JavaBean-style setter method
    @Autowired
    public void setNotificationService(NotificationService notificationService) {
        this.notificationService = notificationService;
        log.info("[SetterInjectionExample] NotificationService injected via setter");
    }

    // Method Injection: injecting dependencies in one arbitrary method
    @Autowired
    public void configureEmail(EmailService emailService) {
        this.emailService = emailService;
        log.info("[SetterInjectionExample] EmailService injected via method injection");
    }

    @GetMapping("/setter-injection")
    public String sendNotifications() {
        log.info("------------- Setter & Method Injection Started -------------");
        log.info("[SetterInjectionExample] Sending notifications...");
        notificationService.notifyUser("Hello from Setter Injection!");
        emailService.sendEmail("Hello from Method Injection!");
        log.info("✅ [SetterInjectionExample] Notifications sent successfully");
        log.info("------------- Setter & Method Injection Ended ---------------");
        return "✅ Notifications sent! Check the logs.";
    }
}

@Slf4j
@Service
class NotificationService {
    public void notifyUser(String message) {
        log.info("[NotificationService] Notification sent with message: {}", message);
    }
}

@Slf4j
@Service
class EmailService {
    public void sendEmail(String content) {
        log.info("[EmailService] Email sent with content: {}", content);
    }
}