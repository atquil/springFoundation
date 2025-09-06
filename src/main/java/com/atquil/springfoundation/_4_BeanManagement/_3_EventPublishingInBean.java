package com.atquil.springfoundation._4_BeanManagement;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.ApplicationEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

/**
 * @author atquil
 */
/**
 * Event producer bean that publishes OrderCreatedEvent.
 * Demonstrates loose coupling by sending events without caring who listens to.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class _3_EventPublishingInBean implements CommandLineRunner {

    private final ApplicationEventPublisher publisher; // Publishes events to Spring context

    @Override
    public void run(String... args) {
        log.info("------------ Event publishing started ---------------");
        publisher.publishEvent(new OrderCreatedEvent(this, "ORD12345"));       // Normal order
        publisher.publishEvent(new OrderCreatedEvent(this, "VIPORDER12345"));  // VIP order
        log.info("-------------Event publishing ended ------------------");
    }
}

// ApplicationEvent: To create Event Object to carry orderId
@Getter
class OrderCreatedEvent extends ApplicationEvent {
    private final String orderId;

    public OrderCreatedEvent(Object source, String orderId) {
        super(source);
        this.orderId = orderId;
    }
}

@Slf4j
@Component
class OrderEventListener {

    @EventListener // Listens to all OrderCreatedEvent instances
    public void handleOrderCreated(OrderCreatedEvent event) {
        log.info("📦 Order received: {}", event.getOrderId());
    }

    @EventListener(condition = "#event.orderId.startsWith('VIP')") // SPeL : Filters VIP orders
    public void handleOnlyVIPOrders(OrderCreatedEvent event) {
        log.info("👑 VIP order processed: {}", event.getOrderId());
    }
}
