package com.atquil.springfoundation._4_BeanManagement._4_BeanScopes;

/**
 * @author atquil
 */

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.WebApplicationContext;

//Demonstrates request and session scoped beans via a REST endpoint.
@Slf4j
@RestController
@RequiredArgsConstructor
public class _3_WebScopeBeanExample {

    private final RequestScopedBean requestScopedBean; // New instance per HTTP request
    private final SessionScopedBean sessionScopedBean; // Same instance per HTTP session

    @GetMapping("/web-scopes-demo")
    public String scopesDemo() {
        log.info("🌐 /web-scopes-demo endpoint hit");

        String requestId = requestScopedBean.getRequestId();
        String sessionId = sessionScopedBean.getSessionData();

        log.info("🔁 RequestScopedBean ID: {}", requestId);
        log.info("🧑‍💻 SessionScopedBean ID: {}", sessionId);

        StringBuilder response = new StringBuilder();
        response.append("API CALL -").append("\n")
                .append("RequestScopedBean ID (new for every request): ")
                .append(requestScopedBean.getRequestId()).append("\n")
                .append("SessionScopedBean ID (same reused bean): ")
                .append(sessionScopedBean.getSessionData());
        return response.toString();
    }
}
//Request-scoped bean — new instance per HTTP request.
@Slf4j
@Component
@Scope(value = WebApplicationContext.SCOPE_REQUEST, proxyMode = ScopedProxyMode.TARGET_CLASS)
class RequestScopedBean {

    public RequestScopedBean() {
        log.info("🔁 [RequestScopedBean] Created: {}", this.hashCode());
    }

    public String getRequestId() {
        return Integer.toHexString(this.hashCode());
    }
}

//Session-scoped bean — reused across multiple requests in the same session.
@Slf4j
@Component
@Scope(value = WebApplicationContext.SCOPE_SESSION, proxyMode = ScopedProxyMode.TARGET_CLASS)
class SessionScopedBean {

    public SessionScopedBean() {
        log.info("🧑‍💻 [SessionScopedBean] Created: {}", this.hashCode());
    }

    public String getSessionData() {
        return Integer.toHexString(this.hashCode());
    }
}