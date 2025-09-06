package com.atquil.springfoundation._2_BeansAndIoC;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

/**
 * @author atquil
 */
// Helps in AOP hooks as well
@Component  // Generic stereotype
@Service    // Business logic layer
@Repository // Data access layer
@Controller // Web layer
public class _1_BeanCreation {
}
