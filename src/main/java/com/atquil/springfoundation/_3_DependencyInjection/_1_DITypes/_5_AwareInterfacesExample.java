package com.atquil.springfoundation._3_DependencyInjection._1_DITypes;

/**
 * @author atquil
 */

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.BeanFactoryAware;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
/**
 * Note:
 * - Spring provides Aware interfaces to let beans access container-level metadata.
 * - These interfaces are invoked by the container during bean initialization.
 *
 * Interfaces used:
 * - ApplicationContextAware: gives access to the full Spring context
 * - BeanFactoryAware: gives access to the lower-level bean factory
 * - BeanNameAware: provides the name assigned to the bean
 */
@Slf4j
@RestController
public class _5_AwareInterfacesExample implements ApplicationContextAware, BeanNameAware, BeanFactoryAware {

    private ApplicationContext applicationContext;
    private BeanFactory beanFactory;
    private String beanName;

    //Injected by Spring during bean initialization thug gives access to the full application context.
    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        this.applicationContext = applicationContext;
        log.info("[AwareInterfacesExample] ApplicationContext injected");
    }

    // Injected by Spring during initialization to access the lower-level bean factory
    @Override
    public void setBeanFactory(BeanFactory beanFactory) throws BeansException {
        this.beanFactory = beanFactory;
        log.info("[AwareInterfacesExample] BeanFactory injected");
    }
    // Injected by Spring during initialization to access name assigned to this bean
    @Override
    public void setBeanName(String name) {
        this.beanName = name;
        log.info("[AwareInterfacesExample] BeanName set to: {}", beanName);
    }

    @GetMapping("/aware-info")
    public String getAwareInfo() {
        StringBuilder sb = new StringBuilder();
        sb
                .append("=== Spring Aware Interfaces Info ===\n\n")
                .append("🔹 _1_ReportGenerator Name: ").append(beanName).append("\n")
                .append("🔹 BeanFactory injected: ").append(beanFactory != null ? "✅ Yes" : "❌ No").append("\n")
                .append("🔹 ApplicationContext injected: ").append(applicationContext != null ? "✅ Yes" : "❌ No").append("\n")
                .append("\n")
                .append("=== All metadata successfully retrieved.=== ");
        return sb.toString();
    }
}
