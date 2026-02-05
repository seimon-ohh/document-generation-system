package com.corporate.docgen.domain.buildingblock;

import com.corporate.docgen.domain.template.BlockType;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import java.time.LocalDateTime;

/**
 * Reusable building blocks that can be saved and shared across templates
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BuildingBlock {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String name;
    
    private String description;
    
    @Enumerated(EnumType.STRING)
    private BlockType type;
    
    private String category; // e.g., "Headers", "Footers", "Regulatory", "Safety"
    
    @Column(columnDefinition = "TEXT")
    private String content;
    
    @Column(columnDefinition = "TEXT")
    private String configuration;
    
    @Column(columnDefinition = "TEXT")
    private String styling;
    
    private String createdBy;
    
    private LocalDateTime createdAt;
    
    @Enumerated(EnumType.STRING)
    private com.corporate.docgen.domain.template.VisibilityScope scope;
    
    private String tags; // Comma-separated tags for searching
    
    private Integer usageCount; // Track how often this block is used
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        if (usageCount == null) usageCount = 0;
    }
}
