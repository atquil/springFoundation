package com.atquil.springfoundation._1_SpringEcosystem;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.context.WebServerApplicationContext;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

/**
 * @author atquil
 */
@Component
@Slf4j
public class _1_ServerName {
    @Autowired
    private WebServerApplicationContext serverContext;

    @PostConstruct
    public void logServerType() {
        String serverType = serverContext.getWebServer().getClass().getSimpleName();
        log.info("🛠 Embedded server in use: {}", serverType);
    }
}
