package com.atquil.springfoundation._4_BeanManagement;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Map;

/***
 * Spring Boot calls all CommandLineRunner beans after the application context is fully initialized.
 * Ensures all beans, including beanLifeCycle, are ready and registered.
 */
@Slf4j
@Configuration
public class _2_BeanManagement implements CommandLineRunner {

    private final ApplicationContext context;
    public _2_BeanManagement(ApplicationContext context) {
        this.context = context;
    }

    @Bean("primaryMessage")
    public String primaryMessageBean() {
        return "Hello from primaryMessage";
    }
    @Bean("secondaryMessage")
    public String secondaryMessageBean() {
        return "Hello from secondaryMessage";
    }

    @Override
    public void run(String... args) {
        log.info("--------------- Bean Management Demo Started ---------------------");
        log.info("📦 ApplicationContext: {}", context.getDisplayName());

        // Lookup by name
        Object beanByName = context.getBean("primaryMessage");
        log.info("🔍 Bean retrieved by name (Object): {}", beanByName);

        // Lookup by type — ambiguous if multiple beans of the same type exist
        try {
            String beanByType = context.getBean(String.class);
            log.info("🔍 Bean retrieved by type: {}", beanByType);
        } catch (Exception e) {
            log.warn("⚠️ Multiple String beans found. Use name+type or getBeansOfType.");
        }
        // Lookup by name and type
        String beanByNameAndType = context.getBean("secondaryMessage", String.class);
        log.info("🔍 Bean retrieved by name and type: {}", beanByNameAndType);

        // Check existence
        boolean exists = context.containsBean("primaryMessage");
        log.info("✅ Does 'primaryMessage' exist? {}", exists);

        // Get all beans of type
        Map<String, _2_BeanManagement> allBeansInClass = context.getBeansOfType(_2_BeanManagement.class);
        log.info("📚 All beans in this class: {}", allBeansInClass.keySet());

        // Get all beans of type
        Map<String, String> allStringBeans = context.getBeansOfType(String.class);
        log.info("📚 All beans of type String: {}", allStringBeans.keySet());

        // List all bean names in container
        String[] beanNames = context.getBeanDefinitionNames();
        log.info("📋 Total beans in context: {}", beanNames.length);

//        for (String name : context.getBeanDefinitionNames()) {
//            Object bean = context.getBean(name);
//            log.info("🔎 Bean name: {} | Type: {}", name, bean.getClass().getSimpleName());
//        }
        log.info("------------------ Bean Management Demo Completed ------------------");
    }
}