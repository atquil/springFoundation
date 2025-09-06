package com.atquil.springfoundation._5_BeanConfiguration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.ImportResource;

/**
 * @author atquil
 */
@Configuration
@ImportResource({"classpath:config/legacy-config.xml", "classpath:config/additional-config.xml"})
public class _2_ImportResourceSupportingLegecy {
    @Bean
    public ModernService modernService() {
        return new ModernService();
    }
}
class ModernService {}
