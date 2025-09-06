package com.atquil.springfoundation._5_BeanConfiguration;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.context.annotation.Lazy;

import java.util.Arrays;

/**
 * @author atquil
 */

/*
 Because of @Component this bean would be singleton and EAGERLY created at startup
 but @Lazy here instructs Spring to postpone the creation of object
 [Note]: applicationContext.containsBean("lazyBeanDemo") will still be true as it always checks
 defination of bean not the object
 */
@Component("lazyBeanDemo")
@Lazy
@Slf4j
class SomeLazyTimeConsumingBean {

    @PostConstruct
    public void initMethod() {
        log.info("[PostConstruct]\uD83D\uDCE6 Object for the bean is created/initiated now !");
        // Simulating a heavy/slow initialization (e.g., connecting to a remote service)
        try {
            Thread.sleep(3000); // Sleep for 5 seconds
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    public void doSomething() {
        log.info("\uD83D\uDEE0 Doing something here");
    }
}
@RestController
@Slf4j

public class _4_LazyBean {

    private final ApplicationContext applicationContext;

    // Conventional field with @Lazy does NOT work with Lombok's @RequiredArgsConstructor!
    // Therefore, use explicit constructor for lazy injection.
    private final SomeLazyTimeConsumingBean someLazyTimeConsumingBean;

    public _4_LazyBean(ApplicationContext applicationContext, @Lazy SomeLazyTimeConsumingBean someLazyTimeConsumingBean) {
        // WHY @Lazy here? This attaches the annotation directly to the injection point so that
        // a proxy is injected and bean is created only when used. Field annotation is ignored
        // unless you configure Lombok to copy it (advanced usage).
        this.applicationContext = applicationContext;
        this.someLazyTimeConsumingBean = someLazyTimeConsumingBean;
    }

    @GetMapping("/lazy-bean-demo")
    public String performAction() {

        log.info("-----------Lazy Bean Demo Started ----------------");

        // Bean Defination Lookup This checks the DEFINITION, not actual instantiation!
        boolean beanExists = applicationContext.containsBean("lazyBeanDemo");
        log.info("[lazyBeanDemo] Bean defination for lazyBeanDemo exist:{}, but object will be created after this ", beanExists);

        // 🔧 Now trigger bean use which will result in object creation (initializes if not present)
        someLazyTimeConsumingBean.doSomething();

        log.info("-----------Lazy Bean Ended ----------------");
        return "Lazy Bean Demo Ended!";
    }
}


