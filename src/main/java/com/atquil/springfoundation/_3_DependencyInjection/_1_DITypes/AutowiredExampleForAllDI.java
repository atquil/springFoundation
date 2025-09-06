package com.atquil.springfoundation._3_DependencyInjection._1_DITypes;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * @author atquil
 */

@Component
class UserRepository {}

@Component
class AuditService {}

@Component 
class AnalyticsService {}

@Component
public class AutowiredExampleForAllDI {
    private UserRepository userRepository;
    private NotificationService notificationService;
    private AnalyticsService analyticsService;

    // Constructor Injection
    @Autowired
    public AutowiredExampleForAllDI(UserRepository userRepository) {
        this.userRepository = userRepository;
        System.out.println("UserService: UserRepository injected via constructor");
    }

    // Setter Injection
    @Autowired
    public void setNotificationService(NotificationService notificationService) {
        this.notificationService = notificationService;
        System.out.println("UserService: NotificationService injected via setter");
    }

    // Field Injection
    @Autowired
    private AuditService auditService;

    // Method Injection (arbitrary method)
    @Autowired
    public void setupAdditionalServices(AnalyticsService analyticsService) {
        this.analyticsService = analyticsService;
        System.out.println("UserService: AnalyticsService injected via method");
    }
}
