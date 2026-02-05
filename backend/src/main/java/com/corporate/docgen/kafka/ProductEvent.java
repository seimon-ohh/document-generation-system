package com.corporate.docgen.kafka;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductEvent {
    private String eventId;
    private String eventType; // CREATED, UPDATED, DELETED
    private String productId;
    private LocalDateTime timestamp;
    private Map<String, Object> productData;
}
