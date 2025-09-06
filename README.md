## 📘 API Documentation with Swagger
This project uses Springdoc OpenAPI to auto-generate interactive API documentation for all REST endpoints.

✅ Dependency
```groovy
// Swagger/OpenAPI UI for Spring Boot 3.5.x
implementation 'org.springdoc:springdoc-openapi-starter-webmvc-ui:2.8.9'
```
✅ Configuration
```groovy
/**
 * 📘 Swagger/OpenAPI Configuration
 * This class customizes the OpenAPI metadata shown in Swagger UI.
 * It sets the title, version, and description of your API docs.
 */
@Configuration
@OpenAPIDefinition(info = @Info(title = "Spring Foundation", version = "v1"))
public class SwaggerConfig {
}

```
🔗 Accessing Swagger UI
```groovy
http://localhost:8080/swagger-ui.html
```