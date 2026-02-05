package com.corporate.docgen.dto;

import com.corporate.docgen.domain.template.TemplateType;
import com.corporate.docgen.domain.template.VisibilityScope;
import lombok.Data;
import lombok.Builder;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
public class TemplateDTO {
    private Long id;
    private String name;
    private String description;
    private TemplateType type;
    private VisibilityScope scope;
    private String createdBy;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private List<TemplateBlockDTO> blocks;
    private String metadata;
    private Integer version;
    private Boolean isActive;
}
