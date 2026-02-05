package com.corporate.docgen.dto;

import com.corporate.docgen.domain.template.TemplateType;
import com.corporate.docgen.domain.template.VisibilityScope;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateTemplateRequest {
    @NotBlank(message = "Template name is required")
    private String name;
    
    private String description;
    
    @NotNull(message = "Template type is required")
    private TemplateType type;
    
    private VisibilityScope scope;
    
    private String createdBy;
}
