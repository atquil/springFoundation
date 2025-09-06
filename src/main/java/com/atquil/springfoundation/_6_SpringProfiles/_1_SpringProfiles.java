package com.atquil.springfoundation._6_SpringProfiles;

import com.zaxxer.hikari.HikariDataSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import javax.sql.DataSource;

/**
 * @author atquil
 */
@Configuration
public class _1_SpringProfiles {

    @Bean
    @Profile("production")
    public HikariDataSource prodDataSource() {
        HikariDataSource ds = new HikariDataSource();
        ds.setJdbcUrl("jdbc:mysql://prod-server/mydb");
        return ds;
    }
    @Bean
    @Profile({"staging", "qa"})
    public DataSource testDataSource() {
        HikariDataSource ds = new HikariDataSource();
        ds.setJdbcUrl("jdbc:mysql://test-server/mydb");
        return ds;
    }
    @Bean
    @Profile(("!production"))// Active on all profiles except production
    public DataSource testDataSourceNotForProduction() {
        HikariDataSource ds = new HikariDataSource();
        ds.setJdbcUrl("jdbc:mysql://test-server/mydb");
        return ds;
    }
}
//Can also be done at class level
@Profile("production")
@Configuration
class ConfigureForProduction{}


