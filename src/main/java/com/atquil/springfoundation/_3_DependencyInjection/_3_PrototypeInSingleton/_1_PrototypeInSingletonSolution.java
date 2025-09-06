package com.atquil.springfoundation._3_DependencyInjection._3_PrototypeInSingleton;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Lookup;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

/**
 * @author atquil
 */

// Prototype-scoped bean: new instance created on each request
@Slf4j
@Component
@Scope("prototype")
@RequiredArgsConstructor
class PrototypeService {
    private final ApplicationContext applicationContext;
    public void performWork(String taskName) {
        log.info("[PrototypeService] Container: {} | Bean Instance: {}, Performing task: {}",
                applicationContext.getId(), System.identityHashCode(this), taskName);
    }
}
@Slf4j
@Component
@RequiredArgsConstructor
public class _1_PrototypeInSingletonSolution {

    private final PrototypeService directlyInjectedWorker;  // Injected once at startup
    private final ObjectProvider<PrototypeService> prototypeServiceUsingObjectProvider; // Lazy Injection
    private final AbstractPrototypeUser abstractPrototypeUser; // Inject the abstract class

    private final ApplicationContext applicationContext;
    // Lookup method (abstract method approach)
    public PrototypeService getPrototypeService() {
        return applicationContext.getBean(PrototypeService.class);
    }
    @PostConstruct
    public void processTasks() {
        log.info("-------STARTING DEMO: Prototype-in-Singleton Problem-----");

        for (int i = 1; i <= 2; i++) {
            directlyInjectedWorker.performWork("Task-" + i);
        }
        log.info("❌ [PROBLEM] Only one instance was used. Prototype scope is broken.");

        log.info("[SOLUTION - 1]: ObjectProvider Solution");
        for (int i = 1; i <= 2; i++) {
            // New instance each time
            PrototypeService service = prototypeServiceUsingObjectProvider.getObject();
            service.performWork("Task-" + i);
        }
        log.info("✅ [CONCLUSION - 1]: Using ObjectProvider each task used a fresh prototype instance.");

        log.info("[SOLUTION - 2]: Lookup Method using ApplicationContext");
        for (int i = 1; i <= 2; i++) {
            PrototypeService service = getPrototypeService();
            service.performWork("Task-" + i);
        }
        log.info("✅ [CONCLUSION - 2]: Lookup Method using ApplicationContext creates fresh instance each time.");

        log.info("[Solution - 3]: Using Lookup in traditional way ");
        abstractPrototypeUser.demonstrateLookup();
        log.info("✅ [CONCLUSION - 3]: Lookup Method using ApplicationContext creates fresh instance each time.");

        log.info("------- Prototype-in-Singleton Problem End -----");
    }
}
// Alternative abstract class approach for lookup method
@Slf4j
@Component
abstract class AbstractPrototypeUser {
    // Lookup method - Spring will override this to return new prototype instances
    @Lookup
    public abstract PrototypeService getPrototypeService();

    public void demonstrateLookup() {
        for (int i = 1; i <= 2; i++) {
            PrototypeService service = getPrototypeService();
            service.performWork("Task-" + i);
        }
        log.info("✅ CONCLUSION: Abstract lookup method provides fresh prototype instances.");
    }
}