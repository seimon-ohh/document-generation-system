package com.corporate.docgen.controller;

import com.corporate.docgen.dto.*;
import com.corporate.docgen.service.TemplateService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/templates")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class TemplateController {
    
    private final TemplateService templateService;
    
    @PostMapping
    public ResponseEntity<TemplateDTO> createTemplate(@Valid @RequestBody CreateTemplateRequest request) {
        TemplateDTO created = templateService.createTemplate(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
    
    @GetMapping
    public ResponseEntity<List<TemplateDTO>> getAllTemplates(
            @RequestParam(required = false) String user) {
        List<TemplateDTO> templates;
        if (user != null) {
            templates = templateService.getTemplatesByUser(user);
        } else {
            templates = templateService.getAllTemplates();
        }
        return ResponseEntity.ok(templates);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<TemplateDTO> getTemplate(@PathVariable Long id) {
        TemplateDTO template = templateService.getTemplate(id);
        return ResponseEntity.ok(template);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<TemplateDTO> updateTemplate(
            @PathVariable Long id,
            @Valid @RequestBody TemplateDTO templateDTO) {
        TemplateDTO updated = templateService.updateTemplate(id, templateDTO);
        return ResponseEntity.ok(updated);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTemplate(@PathVariable Long id) {
        templateService.deleteTemplate(id);
        return ResponseEntity.noContent().build();
    }
    
    @PostMapping("/{id}/duplicate")
    public ResponseEntity<TemplateDTO> duplicateTemplate(
            @PathVariable Long id,
            @RequestParam String newName,
            @RequestParam(defaultValue = "system") String createdBy) {
        TemplateDTO duplicated = templateService.duplicateTemplate(id, newName, createdBy);
        return ResponseEntity.status(HttpStatus.CREATED).body(duplicated);
    }
    
    @GetMapping("/accessible")
    public ResponseEntity<List<TemplateDTO>> getAccessibleTemplates(
            @RequestParam String user) {
        List<TemplateDTO> templates = templateService.getAccessibleTemplates(user);
        return ResponseEntity.ok(templates);
    }
}
