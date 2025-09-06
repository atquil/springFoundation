package com.atquil.springfoundation._4_BeanManagement;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

@Slf4j
@Component("beanLifeCycle") // Bean name in the Spring container
public class _1_BeanLifeCycle implements ApplicationContextAware {

    private String inputString; // Simple state variable to show changes during lifecycle events
    private ApplicationContext applicationContext; // Injected by Spring

    // Constructor — called when Spring creates the bean instance
    public _1_BeanLifeCycle() {
        log.info("----------- _1_BeanLifeCycle Demo Starts -------- ");
        log.info("🛠️ [Constructor] Bean instance is being created.");
    }

    // Spring injects ApplicationContext here
    @Override
    public void setApplicationContext(ApplicationContext applicationContext) {
        this.applicationContext = applicationContext;
        log.info("📦 [ApplicationContextAware] ApplicationContext injected: {}", applicationContext.getId());
    }

    // Called after bean instantiation and dependency injection
    @PostConstruct
    public void init() {
        log.info("🚀 [PostConstruct] Bean initialization started.");
        mySimpleMethod("Initialization phase");
        log.info("✅ [PostConstruct] Bean initialized.");
    }

    // Simulates business logic or state change
    public void mySimpleMethod(String input) {
        this.inputString = input;
        log.info("🔧 [mySimpleMethod] Current inputString: {}", inputString);
    }

    // Called when Spring context is shutting down
    @PreDestroy
    public void destroy() {
        log.info("🧹 [PreDestroy] Bean destruction started.");
        log.info("📋 [PreDestroy] Bean names in context: {}", (Object[]) applicationContext.getBeanNamesForType(this.getClass()));

        String[] beanNames = applicationContext.getBeanNamesForType(this.getClass());
        boolean beanPresent = applicationContext.containsBean("beanLifeCycle");

        log.info("🔍 [PreDestroy] Is 'beanLifeCycle' still present? {}", beanPresent);
        log.info("🔍 [PreDestroy] Bean names of this type:");
        for (String name : beanNames) {
            log.info("   - {}", name);
        }

        mySimpleMethod("---Destroyed---");
        log.info("🧼 [PreDestroy] Bean cleanup complete.");
        log.info("----------- _1_BeanLifeCycle Demo Ends -------- ");
    }
}