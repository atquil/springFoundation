package com.atquil.springfoundation._7_SpringExpressionLanguage;

import jakarta.annotation.PostConstruct;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class SpringExpressionLanguage {

    // ✅ Java System Property
    // Automatically available from JVM. Can be overridden with: -Duser.name=atul
    @Value("#{systemProperties['user.name']}")
    private String systemUser;

    // ✅ OS Environment Variable
    // Set in terminal or system config: export JAVA_HOME=/path/to/java
    @Value("#{systemEnvironment['JAVA_HOME']}")
    private String javaHome;

    // ✅ Literal Expression
    // Hardcoded string transformed using method call
    @Value("#{'spring boot'.toUpperCase()}")
    private String upperCaseValue;

    // ✅ Static Method Call
    // Dynamically generated UUID at runtime
    @Value("#{T(java.util.UUID).randomUUID().toString()}")
    private String randomId;

    // ✅ Spring Property (with fallback using ternary)
    // Set in application.yaml: custom.message=Hello from config
    @Value("#{environment['custom.message'] != null ? environment['custom.message'] : 'Default Message'}")
    private String customMessage;

    // ✅ Spring Property (Elvis operator)
    // Same as above, shorter syntax
    @Value("#{environment['custom.message'] ?: 'Default Message'}")
    private String elvisMessage;

    // ✅ Static Method Call
    // Injects current timestamp at runtime
    @Value("#{T(java.time.LocalDateTime).now()}")
    private Object currentTime;

    // ✅ Bean Property Access
    // Accesses property from another Spring bean named configProperties
    @Value("#{configProperties.name}")
    private String configName;

    private final Environment environment;
    public SpringExpressionLanguage(Environment environment) {
        this.environment = environment;
    }

    @PostConstruct
    public void logSpELValues() {
        log.info("========== SpringExpressionLanguage Start ==========");
        log.info("🧠 Spring Expression Language — Real-World Use Cases");
        log.info("👤 System Property [user.name]: {}", systemUser);
        log.info("🌍 Environment Variable [JAVA_HOME]: {}", javaHome);
        log.info("🔠 Method Call on Literal ('spring boot'.toUpperCase()): {}", upperCaseValue);
        log.info("🆔 Static Method (UUID.randomUUID()): {}", randomId);
        log.info("📦 Conditional Fallback (custom.message): {}", customMessage);
        log.info("📦 Elvis Operator (custom.message ?: default): {}", elvisMessage);
        log.info("⏰ Current Time (LocalDateTime.now()): {}", currentTime);
        log.info("⚙️ Bean Property Access (configProperties.name): {}", configName);
        log.info("========== SpringExpressionLanguage End ==========");

    }
}

// ✅ Supporting Bean for Property Access
@Component
@Data
class ConfigProperties {
    private String name = "MyAppConfig";
}