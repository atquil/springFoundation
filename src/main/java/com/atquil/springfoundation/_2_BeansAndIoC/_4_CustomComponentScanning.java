package com.atquil.springfoundation._2_BeansAndIoC;

import external.atquil.service.SomeExternalClassForComponentScan;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.Arrays;

/**
 * @author atquil
 */

@ComponentScan(basePackages = {
        "external.atquil.repo",
        "external.atquil.service"
})
@Component
@RequiredArgsConstructor
@Slf4j
public class _4_CustomComponentScanning {
    private final ApplicationContext context;

    @PostConstruct
    public void init() {
        log.info("🔍 Starting custom component scan...");
        Arrays.stream(context.getBeanDefinitionNames())
                .filter(name -> name.contains("someExternal"))
                .forEach(name -> log.info("✅ Discovered external bean: {}", name));
    }
}

/**
 * Avoid scanning entire external packages unless necessary.
 * This can lead to longer startup times and unintended bean registration.
 */
@ComponentScan(basePackages = "external.atquil")
class _4_AvoidBraodComponentScanning {
    // No logic here — just demonstrates the risk of overly broad scanning.
}
