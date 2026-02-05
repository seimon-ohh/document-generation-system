package com.corporate.docgen.dto;

import com.corporate.docgen.domain.template.BlockType;
import lombok.Data;
import lombok.Builder;

@Data
@Builder
public class TemplateBlockDTO {
    private Long id;
    private BlockType type;
    private Integer order;
    private String content;
    private String configuration;
    private String dataBinding;
    private String styling;
    private Boolean isRequired;
    private Boolean isVisible;
}
