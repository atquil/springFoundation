package com.atquil.springfoundation._5_BeanConfiguration;


import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

/**
 * @author atquil
 */
@Slf4j
@Configuration // Source of Spring bean definitions
@PropertySource("classpath:config/external.properties") // Load external properties
public class _1_JavaConfig {

    private final String customMessage;
    private final String externalCustomMessage;

    // Inject properties via constructor
    public _1_JavaConfig(
            @Value("${custom.message}") String customMessage,
            @Value("${external.custom.message}") String externalCustomMessage) {
        this.customMessage = customMessage;
        this.externalCustomMessage = externalCustomMessage;
    }

    // Create bean only if message.enabled=true
    @Bean(name = "myMessageServiceBean")
    @ConditionalOnProperty(name = "message.enabled", havingValue = "true")
    public MessageService messageService() {
        return new MessageService(customMessage, externalCustomMessage);
    }

    // Bean with init and destroy lifecycle hooks
    @Bean(initMethod = "init", destroyMethod = "cleanup")
    public CacheService cacheService() {
        return new CacheService();
    }

    // Service bean created conditionally
    @RequiredArgsConstructor
    public static class MessageService {
        private final String customMessage;
        private final String externalCustomMessage;

        public String getMessage() {
            return "Custom Message: " + customMessage + "; External Message: " + externalCustomMessage;
        }
    }

    // Lifecycle-managed bean
    @Slf4j
    public static class CacheService {
        public void init() {
            log.info("🧊 [CacheService] Initialized");
        }
        public void cleanup() {
            log.info("🔥 [CacheService] Cleaned up");
        }
    }

    // REST controller using optional injection
    @Slf4j
    @RestController
    @RequiredArgsConstructor
    public static class MessageController {

        private final Optional<MessageService> messageService;

        @GetMapping("/bean-app-config-message")
        public String getMessage() {
            log.info("📨 /bean-app-config-message endpoint hit");

            return messageService
                    .map(MessageService::getMessage)
                    .orElse("Message service disabled, fallback external message used.");
        }
    }
}