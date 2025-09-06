package com.atquil.springfoundation._4_BeanManagement;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.context.annotation.DependsOn;
import org.springframework.stereotype.Component;

/**
 * @author atquil
 */
@Component
@Slf4j
public class _6_DependsOnBean implements CommandLineRunner {
    @Override
    public void run(String... args) throws Exception {
        log.info("--------------DependsOnBean---------------");
        log.info("✅ Application started successfully!");
    }
    // Bean that must be created before CacheService
    @Component("dbService")
    @Slf4j
    public static class DatabaseService {
        @PostConstruct
        public void init() {
            log.info("🔵 [DependsOn] DatabaseService initialized");
        }
    }
    // CacheService depends on DatabaseService
    @Component
    @DependsOn("dbService")
    @Slf4j
    public static class CacheService {
        @PostConstruct
        public void init() {
            log.info("🟡 [DependsOn] CacheService initialized after DatabaseService");
        }
    }
    // Bean loaded only if CacheService exists
    @Component
    @ConditionalOnBean(CacheService.class)
    @Slf4j
    public static class ReportingService {
        @PostConstruct
        public void init() {
            log.info("🟢 [ConditionalOnBean] ReportingService initialized because CacheService is present");
        }
    }
}

