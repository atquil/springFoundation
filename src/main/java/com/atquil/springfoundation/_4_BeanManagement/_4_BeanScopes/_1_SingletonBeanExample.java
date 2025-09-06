package com.atquil.springfoundation._4_BeanManagement._4_BeanScopes;



import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
/**
 * @author atquil
 */

/**
 * Singleton-scoped bean:
 * - Only one instance per Spring container (default)
 * - Shared across whole application
 * - Good for stateless, reusable and thread-safe services
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class _1_SingletonBeanExample {

    private final ObjectProvider<SingletonBean> singletonBeanProvider;

    @PostConstruct
    public void demonstrate() {

        SingletonBean b1 = singletonBeanProvider.getObject(); // First retrieval
        SingletonBean b2 = singletonBeanProvider.getObject(); // Second retrieval

        log.info("Instance 1 hashCode: {}", b1.hashCode());
        log.info("Instance 2 hashCode: {}", b2.hashCode());
        log.info("Same instance? {}", (b1 == b2));

        log.info("-----------Singleton Scope Demo Ended-----------");
    }
}

/**
 * Singleton-scoped bean — one instance per Spring container.
 */
@Slf4j
@Component
@Scope("singleton") // Default scope; included for clarity
class SingletonBean {
    public SingletonBean() {
        log.info("--------Singleton Scope Demo Started ---------");
        log.info("🧱 [SingletonBean] Created with hashCode: {}", this.hashCode());
    }
}