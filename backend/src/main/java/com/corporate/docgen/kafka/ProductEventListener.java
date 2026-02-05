package com.corporate.docgen.kafka;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.Message;
import java.util.function.Consumer;

@Configuration
@RequiredArgsConstructor
@Slf4j
public class ProductEventListener {
    
    /**
     * Kafka consumer for product events from PIM system
     * This uses Spring Cloud Stream functional programming model
     */
    @Bean
    public Consumer<Message<ProductEvent>> productEvents() {
        return message -> {
            ProductEvent event = message.getPayload();
            log.info("Received product event: {} for product {}", 
                    event.getEventType(), event.getProductId());
            
            // Process product update
            handleProductEvent(event);
        };
    }
    
    private void handleProductEvent(ProductEvent event) {
        switch (event.getEventType()) {
            case "CREATED":
                log.info("New product created: {}", event.getProductId());
                // Could trigger automatic document generation if configured
                break;
            case "UPDATED":
                log.info("Product updated: {}", event.getProductId());
                // Could invalidate cache or trigger document regeneration
                break;
            case "DELETED":
                log.info("Product deleted: {}", event.getProductId());
                // Could archive related documents
                break;
            default:
                log.warn("Unknown event type: {}", event.getEventType());
        }
    }
}
