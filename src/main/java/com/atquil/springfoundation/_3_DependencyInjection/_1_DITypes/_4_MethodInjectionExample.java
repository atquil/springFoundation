package com.atquil.springfoundation._3_DependencyInjection._1_DITypes;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Lookup;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

/**
 * @author atquil
 */

/**
 * Key Concepts:
 * - @Lookup allows method-level injection to dynamically retrieve a new prototype bean instance on each invocation.
 * - @Autowired injects a singleton bean once at container startup and reuses the single instance.
 */
@RestController
@Slf4j
public abstract class _4_MethodInjectionExample {

    /**
     * This abstract method is annotated with @Lookup, which instructs Spring to override it at runtime.
     * It returns a new instance of the prototype-scoped LookupTaskHandler bean on every call.
     *
     * Important:
     * - The method must be abstract or have a non-final/non-private implementation for Spring to override it.
     * - This approach solves the common problem of getting new prototype instances inside singleton beans.
     */
    @Lookup
    protected abstract LookupTaskHandler getTaskHandler();

    // Instance created at time of startup and same instance will be reused
    @Autowired //Field Injection only for demo to compare.
    private SingletonTaskHandler singletonTaskHandler;

     // For each task: a new prototype bean instance is fetched using the @Lookup method, but singleton bean is reused
    @GetMapping("/lookup-vs-autowired-injection")
    public String handleTasks() {
        log.info("------------- Method Injection Started -------------");
        List<String> tasks = Arrays.asList("Task-A", "Task-B");
        StringBuilder sb = new StringBuilder();

        log.info("[Singleton] Singleton has has: {} which should remain same", singletonTaskHandler.hashCode());

        sb.append("=== Task Handling Report ===\n\n");
        for (String task : tasks) {
            // Each call returns a new instance of the prototype bean
            LookupTaskHandler prototypeHandler = getTaskHandler();
            sb.append("🔹 Task: ").append(task).append("\n")
                    .append("   - [Prototype] Prototype LookupTaskHandler instance hash: ").append(prototypeHandler.hashCode()).append("\n")
                    .append("   - [Singleton] SReusing SingletonTaskHandler instance hash: ").append(singletonTaskHandler.hashCode()).append("\n\n");
            prototypeHandler.handle(task);
            singletonTaskHandler.handle(task);
        }
        sb.append("=======All tasks handled successfully======");
        log.info("------------- Method Injection Ended ---------------");
        return sb.toString();
    }
}

//Create a new instance each time requested via @Lookup, useful for short-lived, stateful or per-request logic
@Component
@Scope("prototype")
@Slf4j
class LookupTaskHandler {
    public void handle(String task) {
        log.info("[Prototype LookupTaskHandler] Handling: " + task);
    }
}

// A single instance is reused, for all request and suitable for stateless, reusable logic
@Component
@Slf4j
class SingletonTaskHandler {
    public void handle(String task) {
        log.info("[SingletonTaskHandler] Handling: " + task);
    }
}
