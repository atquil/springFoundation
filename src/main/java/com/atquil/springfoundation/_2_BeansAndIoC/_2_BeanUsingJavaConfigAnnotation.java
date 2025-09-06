package com.atquil.springfoundation._2_BeansAndIoC;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author atquil
 */
class CustomMessageService {}

@Configuration
@Slf4j //Environment aware logging
public class _2_BeanUsingJavaConfigAnnotation  {
    @Bean
    public CustomMessageService customMessageService() {
        log.info("Creating MessageService bean via Java Config");
        return new CustomMessageService();
    }
}
