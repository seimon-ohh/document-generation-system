package com.corporate.docgen.kafka;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DocumentGeneratedEvent {
    private String eventId;
    private Long jobId;
    private String documentId;
    private String productId;
    private String documentPath;
    private String templateName;
    private LocalDateTime generatedAt;
    private String status; // SUCCESS, FAILED
    private String errorMessage;
}
