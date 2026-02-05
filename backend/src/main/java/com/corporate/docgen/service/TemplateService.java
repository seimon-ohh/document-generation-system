package com.corporate.docgen.service;

import com.corporate.docgen.domain.template.*;
import com.corporate.docgen.dto.*;
import com.corporate.docgen.repository.TemplateRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class TemplateService {
    
    private final TemplateRepository templateRepository;
    
    @Transactional
    public TemplateDTO createTemplate(CreateTemplateRequest request) {
        log.info("Creating new template: {}", request.getName());
        
        Template template = Template.builder()
                .name(request.getName())
                .description(request.getDescription())
                .type(request.getType())
                .scope(request.getScope() != null ? request.getScope() : VisibilityScope.PRIVATE)
                .createdBy(request.getCreatedBy() != null ? request.getCreatedBy() : "system")
                .build();
        
        Template saved = templateRepository.save(template);
        log.info("Template created with ID: {}", saved.getId());
        
        return toDTO(saved);
    }
    
    @Transactional
    public TemplateDTO updateTemplate(Long id, TemplateDTO dto) {
        log.info("Updating template: {}", id);
        
        Template template = templateRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Template not found: " + id));
        
        template.setName(dto.getName());
        template.setDescription(dto.getDescription());
        template.setType(dto.getType());
        template.setScope(dto.getScope());
        template.setMetadata(dto.getMetadata());
        
        // Update blocks
        template.getBlocks().clear();
        if (dto.getBlocks() != null) {
            dto.getBlocks().forEach(blockDTO -> {
                TemplateBlock block = TemplateBlock.builder()
                        .type(blockDTO.getType())
                        .order(blockDTO.getOrder())
                        .content(blockDTO.getContent())
                        .configuration(blockDTO.getConfiguration())
                        .dataBinding(blockDTO.getDataBinding())
                        .styling(blockDTO.getStyling())
                        .isRequired(blockDTO.getIsRequired())
                        .isVisible(blockDTO.getIsVisible())
                        .build();
                template.addBlock(block);
            });
        }
        
        Template updated = templateRepository.save(template);
        log.info("Template updated: {}", id);
        
        return toDTO(updated);
    }
    
    public TemplateDTO getTemplate(Long id) {
        Template template = templateRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Template not found: " + id));
        return toDTO(template);
    }
    
    public List<TemplateDTO> getAllTemplates() {
        return templateRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    public List<TemplateDTO> getTemplatesByUser(String username) {
        return templateRepository.findByCreatedBy(username).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    public List<TemplateDTO> getAccessibleTemplates(String username) {
        // Get templates that user can access (private + organization + public)
        List<VisibilityScope> scopes = List.of(
                VisibilityScope.ORGANIZATION,
                VisibilityScope.PUBLIC
        );
        return templateRepository.findByScopeIn(scopes).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    @Transactional
    public void deleteTemplate(Long id) {
        log.info("Deleting template: {}", id);
        templateRepository.deleteById(id);
    }
    
    @Transactional
    public TemplateDTO duplicateTemplate(Long id, String newName, String createdBy) {
        log.info("Duplicating template: {}", id);
        
        Template original = templateRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Template not found: " + id));
        
        Template duplicate = Template.builder()
                .name(newName)
                .description(original.getDescription())
                .type(original.getType())
                .scope(VisibilityScope.PRIVATE)
                .createdBy(createdBy)
                .metadata(original.getMetadata())
                .build();
        
        // Copy blocks
        original.getBlocks().forEach(block -> {
            TemplateBlock newBlock = TemplateBlock.builder()
                    .type(block.getType())
                    .order(block.getOrder())
                    .content(block.getContent())
                    .configuration(block.getConfiguration())
                    .dataBinding(block.getDataBinding())
                    .styling(block.getStyling())
                    .isRequired(block.getIsRequired())
                    .isVisible(block.getIsVisible())
                    .build();
            duplicate.addBlock(newBlock);
        });
        
        Template saved = templateRepository.save(duplicate);
        log.info("Template duplicated with new ID: {}", saved.getId());
        
        return toDTO(saved);
    }
    
    private TemplateDTO toDTO(Template template) {
        return TemplateDTO.builder()
                .id(template.getId())
                .name(template.getName())
                .description(template.getDescription())
                .type(template.getType())
                .scope(template.getScope())
                .createdBy(template.getCreatedBy())
                .createdAt(template.getCreatedAt())
                .updatedAt(template.getUpdatedAt())
                .blocks(template.getBlocks() != null ? 
                        template.getBlocks().stream()
                                .map(this::toBlockDTO)
                                .collect(Collectors.toList()) : 
                        null)
                .metadata(template.getMetadata())
                .version(template.getVersion())
                .isActive(template.getIsActive())
                .build();
    }
    
    private TemplateBlockDTO toBlockDTO(TemplateBlock block) {
        return TemplateBlockDTO.builder()
                .id(block.getId())
                .type(block.getType())
                .order(block.getOrder())
                .content(block.getContent())
                .configuration(block.getConfiguration())
                .dataBinding(block.getDataBinding())
                .styling(block.getStyling())
                .isRequired(block.getIsRequired())
                .isVisible(block.getIsVisible())
                .build();
    }
}
