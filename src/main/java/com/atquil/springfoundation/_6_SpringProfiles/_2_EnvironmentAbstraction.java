package com.atquil.springfoundation._6_SpringProfiles;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.core.env.Profiles;
import org.springframework.stereotype.Component;

import java.util.Arrays;

/**
 * @author atquil
 */
@Component
@Slf4j
public class _2_EnvironmentAbstraction {

    @Autowired
    private Environment environment;

    @PostConstruct
    public void displayEnvironmentInfo() {
        log.info("========== Environment Inspection Start ==========");

        // Active Profiles
        String[] activeProfiles = environment.getActiveProfiles();
        log.info("🔹 Active Profiles: {}", Arrays.toString(activeProfiles));

        // Default Profiles
        String[] defaultProfiles = environment.getDefaultProfiles();
        log.info("🔹 Default Profiles: {}", Arrays.toString(defaultProfiles));

        // Profile Check
        boolean isProd = environment.acceptsProfiles(Profiles.of("production"));
        log.info("🔹 Is 'production' profile active? {}", isProd);

        // Property Values
        String customMessage = environment.getProperty("custom.message", "Not Set");
        int maxConnections = environment.getProperty("database.max.connections", Integer.class, 10);
        log.info("🔹 Property [custom.message]: {}", customMessage);
        log.info("🔹 Property [database.max.connections]: {}", maxConnections);

        // Property Existence
        boolean hasExternalMessage = environment.containsProperty("external.custom.message");
        log.info("🔹 Property [external.custom.message] exists? {}", hasExternalMessage);

        log.info("========== Environment Inspection End ==========");
    }
}

