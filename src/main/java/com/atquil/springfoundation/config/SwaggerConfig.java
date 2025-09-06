package com.atquil.springfoundation.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

/**
 * @author atquil
 */

/**
 * 📘 Swagger/OpenAPI Configuration
 * This class customizes the OpenAPI metadata shown in Swagger UI.
 * It sets the title, version, and description of your API docs.
 */
@Configuration
@OpenAPIDefinition(info = @Info(title = "Spring Foundation ", version = "v1"))
public class SwaggerConfig {
}
