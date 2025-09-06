package com.atquil.springfoundation._5_BeanConfiguration;

import jakarta.annotation.PostConstruct;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author atquil
 */

@Data
class CarEngineInnerBean {
    private String type;
}

@Slf4j
@RequiredArgsConstructor
class Car {

    private final CarEngineInnerBean engine;

    @PostConstruct
    public void init() {
        log.info("3. Now the Car bean(Object) is created with engine type: {}", engine.getType());
        log.info("---------- Inner Bean End----------");
    }
}

@Slf4j
@Configuration
public class _5_InnerBean {

    @Bean
    public Car car() {
        log.info("---------- Inner Bean ----------");
        log.info("1. Creating Car bean");
        // Engine is created here internally, NOT a Spring bean
        return new Car(createEngine());
    }

    private CarEngineInnerBean createEngine() {
        log.info("2. CarBean will trigger creation of CarEngineInnerBean (inner bean simulation)");
        CarEngineInnerBean engine = new CarEngineInnerBean();
        engine.setType("V8");
        return engine;
    }
}