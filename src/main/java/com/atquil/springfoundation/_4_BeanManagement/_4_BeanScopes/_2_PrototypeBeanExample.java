package com.atquil.springfoundation._4_BeanManagement._4_BeanScopes;

/**
 * @author atquil
 */

import jakarta.annotation.PostConstruct;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.util.UUID;

//Demonstrates that prototype beans return a new instance each time.
@Slf4j
@Component
@RequiredArgsConstructor
public class _2_PrototypeBeanExample {

    private final ObjectProvider<PrototypeBean> prototypeBeanProvider;

    @PostConstruct
    public void demonstrate() {

        PrototypeBean b1 = prototypeBeanProvider.getObject(); // First instance
        PrototypeBean b2 = prototypeBeanProvider.getObject(); // Second instance

        log.info("Instance 1 hashCode: {}, ID: {}", b1.hashCode(), b1.getId());
        log.info("Instance 2 hashCode: {}, ID: {}", b2.hashCode(), b2.getId());
        log.info("Same instance? {}", (b1 == b2));

        log.info("-------------- Prototype Scope Demo Ended -------------- ");
    }
}

@Slf4j
@Component
@Scope("prototype") //Prototype-scoped bean — new instance on each request.
@Getter
class PrototypeBean {

    private final String id = UUID.randomUUID().toString(); // Unique ID per instance
    public PrototypeBean() {
        log.info("-------------- Prototype Scope Demo Start -------------- ");
        log.info("🧪 [PrototypeBean] Created with ID: {}", id);
    }
}