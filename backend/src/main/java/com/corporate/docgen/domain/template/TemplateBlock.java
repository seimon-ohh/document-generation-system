package com.corporate.docgen.domain.template;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TemplateBlock {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "template_id")
    @JsonIgnore
    private Template template;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BlockType type;
    
    @Column(name = "block_order", nullable = false)
    private Integer order;
    
    @Column(columnDefinition = "TEXT")
    private String content; // Static text, HTML, or reference
    
    @Column(columnDefinition = "TEXT")
    private String configuration; // JSON string for block-specific settings
    
    private String dataBinding; // Reference to PIM field (e.g., "product.name", "product.cas_number")
    
    @Column(columnDefinition = "TEXT")
    private String styling; // JSON string for styling (font, color, alignment, etc.)
    
    private Boolean isRequired;
    
    @Builder.Default
    private Boolean isVisible = true;
}
