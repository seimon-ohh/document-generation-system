package com.corporate.docgen.service;

import com.corporate.docgen.domain.approval.*;
import com.corporate.docgen.repository.ApprovalWorkflowRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ApprovalWorkflowService {
    
    private final ApprovalWorkflowRepository workflowRepository;
    
    @Transactional
    public ApprovalWorkflow createWorkflow(ApprovalWorkflow workflow) {
        log.info("Creating approval workflow for template: {}", workflow.getTemplateId());
        
        // Set initial status
        workflow.setStatus(ApprovalStatus.PENDING);
        
        // Set up approval steps if not provided
        if (workflow.getSteps().isEmpty()) {
            createDefaultApprovalSteps(workflow);
        }
        
        return workflowRepository.save(workflow);
    }
    
    private void createDefaultApprovalSteps(ApprovalWorkflow workflow) {
        // Default 2-step approval process
        ApprovalStep supervisorStep = ApprovalStep.builder()
                .stepOrder(0)
                .approverEmail("supervisor@company.com")
                .approverRole("Supervisor")
                .status(ApprovalStatus.PENDING)
                .isRequired(true)
                .build();
        workflow.addStep(supervisorStep);
        
        ApprovalStep qualityStep = ApprovalStep.builder()
                .stepOrder(1)
                .approverEmail("quality@company.com")
                .approverRole("Quality Manager")
                .status(ApprovalStatus.PENDING)
                .isRequired(true)
                .build();
        workflow.addStep(qualityStep);
    }
    
    @Transactional
    public ApprovalWorkflow approveStep(Long workflowId, Long stepId, String comments) {
        log.info("Approving workflow step: {} for workflow: {}", stepId, workflowId);
        
        ApprovalWorkflow workflow = workflowRepository.findById(workflowId)
                .orElseThrow(() -> new RuntimeException("Workflow not found: " + workflowId));
        
        ApprovalStep currentStep = workflow.getSteps().stream()
                .filter(s -> s.getId().equals(stepId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Step not found: " + stepId));
        
        currentStep.setStatus(ApprovalStatus.APPROVED);
        currentStep.setReviewedAt(LocalDateTime.now());
        currentStep.setComments(comments);
        
        // Check if all steps are approved
        boolean allApproved = workflow.getSteps().stream()
                .filter(ApprovalStep::getIsRequired)
                .allMatch(s -> s.getStatus() == ApprovalStatus.APPROVED);
        
        if (allApproved) {
            workflow.setStatus(ApprovalStatus.APPROVED);
            workflow.setCompletedAt(LocalDateTime.now());
            log.info("Workflow approved: {}", workflowId);
            
            // TODO: Trigger document generation job
        } else {
            // Move to next step
            workflow.setStatus(ApprovalStatus.IN_REVIEW);
        }
        
        return workflowRepository.save(workflow);
    }
    
    @Transactional
    public ApprovalWorkflow rejectStep(Long workflowId, Long stepId, String comments) {
        log.info("Rejecting workflow step: {} for workflow: {}", stepId, workflowId);
        
        ApprovalWorkflow workflow = workflowRepository.findById(workflowId)
                .orElseThrow(() -> new RuntimeException("Workflow not found: " + workflowId));
        
        ApprovalStep currentStep = workflow.getSteps().stream()
                .filter(s -> s.getId().equals(stepId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Step not found: " + stepId));
        
        currentStep.setStatus(ApprovalStatus.REJECTED);
        currentStep.setReviewedAt(LocalDateTime.now());
        currentStep.setComments(comments);
        
        workflow.setStatus(ApprovalStatus.REJECTED);
        workflow.setCompletedAt(LocalDateTime.now());
        workflow.setComments(comments);
        
        return workflowRepository.save(workflow);
    }
    
    public List<ApprovalWorkflow> getAllWorkflows() {
        return workflowRepository.findAll();
    }
    
    public ApprovalWorkflow getWorkflow(Long id) {
        return workflowRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Workflow not found: " + id));
    }
    
    public List<ApprovalWorkflow> getWorkflowsByStatus(ApprovalStatus status) {
        return workflowRepository.findByStatus(status);
    }
    
    public List<ApprovalWorkflow> getPendingWorkflowsForApprover(String approverEmail) {
        return workflowRepository.findPendingWorkflowsForApprover(approverEmail, ApprovalStatus.PENDING);
    }
}
