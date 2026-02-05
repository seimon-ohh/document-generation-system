package com.corporate.docgen.domain.template;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Template {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String name;
    
    private String description;
    
    @Enumerated(EnumType.STRING)
    private TemplateType type; // PDF, WORD, EXCEL
    
    @Enumerated(EnumType.STRING)
    private VisibilityScope scope; // PRIVATE, ORGANIZATION, PUBLIC
    
    private String createdBy;
    
    private LocalDateTime createdAt;
    
    private LocalDateTime updatedAt;
    
    @OneToMany(mappedBy = "template", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("order ASC")
    @Builder.Default
    private List<TemplateBlock> blocks = new ArrayList<>();
    
    @Column(columnDefinition = "TEXT")
    private String metadata; // JSON string for additional settings
    
    private Integer version;
    
    private Boolean isActive;
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
        if (version == null) version = 1;
        if (isActive == null) isActive = true;
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
    
    public void addBlock(TemplateBlock block) {
        blocks.add(block);
        block.setTemplate(this);
    }
    
    public void removeBlock(TemplateBlock block) {
        blocks.remove(block);
        block.setTemplate(null);
    }
}
