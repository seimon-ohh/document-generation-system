package com.corporate.docgen.domain.generation;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DocumentGenerationJob {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private Long templateId;
    
    private Long approvalWorkflowId;
    
    @Enumerated(EnumType.STRING)
    @Builder.Default
    private JobStatus status = JobStatus.QUEUED;
    
    private String requestedBy;
    
    private LocalDateTime requestedAt;
    
    private LocalDateTime startedAt;
    
    private LocalDateTime completedAt;
    
    @Column(columnDefinition = "TEXT")
    private String productIds; // JSON array of product IDs to generate documents for
    
    private Integer totalDocuments;
    
    @Builder.Default
    private Integer processedDocuments = 0;
    
    @Builder.Default
    private Integer successfulDocuments = 0;
    
    @Builder.Default
    private Integer failedDocuments = 0;
    
    @Column(columnDefinition = "TEXT")
    private String errorLog;
    
    private String outputPath; // Where generated documents are stored
    
    @PrePersist
    protected void onCreate() {
        if (requestedAt == null) {
            requestedAt = LocalDateTime.now();
        }
    }
}
