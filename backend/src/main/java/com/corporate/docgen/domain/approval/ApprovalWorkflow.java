package com.corporate.docgen.domain.approval;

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
public class ApprovalWorkflow {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String requestedBy;
    
    @Enumerated(EnumType.STRING)
    private WorkflowType workflowType;
    
    @Enumerated(EnumType.STRING)
    @Builder.Default
    private ApprovalStatus status = ApprovalStatus.PENDING;
    
    private Long templateId;
    
    private String templateName;
    
    @Column(columnDefinition = "TEXT")
    private String generationRequest; // JSON with details about what to generate
    
    private Integer totalDocumentsToGenerate;
    
    private LocalDateTime requestedAt;
    
    private LocalDateTime completedAt;
    
    @OneToMany(mappedBy = "workflow", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("stepOrder ASC")
    @Builder.Default
    private List<ApprovalStep> steps = new ArrayList<>();
    
    @Column(columnDefinition = "TEXT")
    private String comments;
    
    @PrePersist
    protected void onCreate() {
        if (requestedAt == null) {
            requestedAt = LocalDateTime.now();
        }
    }
    
    public void addStep(ApprovalStep step) {
        steps.add(step);
        step.setWorkflow(this);
    }
    
    public ApprovalStep getCurrentStep() {
        return steps.stream()
                .filter(step -> step.getStatus() == ApprovalStatus.PENDING)
                .findFirst()
                .orElse(null);
    }
    
    public boolean isComplete() {
        return status == ApprovalStatus.APPROVED || status == ApprovalStatus.REJECTED;
    }
}
