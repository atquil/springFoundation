package com.atquil.springfoundation._5_BeanConfiguration;

import com.zaxxer.hikari.HikariDataSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

import javax.sql.DataSource;

/**
 * @author atquil
 */
@Configuration
@Import({DatabaseConfig.class, WebConfig.class})
public class _3_ImportForMultiConfiguration {
    // Even though there is no @Component on DataSource
    // a bean has been created due to Import
}

class DatabaseConfig {
    // Database Configuration
    @Bean
    public DataSource parentDataSource() {
        // Configure and return your DataSource
        return new HikariDataSource();
    }
}

class WebConfig {}
