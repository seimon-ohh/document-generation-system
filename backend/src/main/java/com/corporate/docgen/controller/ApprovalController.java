package com.corporate.docgen.controller;

import com.corporate.docgen.domain.approval.ApprovalStatus;
import com.corporate.docgen.domain.approval.ApprovalWorkflow;
import com.corporate.docgen.service.ApprovalWorkflowService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/approvals")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ApprovalController {
    
    private final ApprovalWorkflowService workflowService;
    
    @PostMapping
    public ResponseEntity<ApprovalWorkflow> createWorkflow(@RequestBody ApprovalWorkflow workflow) {
        ApprovalWorkflow created = workflowService.createWorkflow(workflow);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
    
    @GetMapping
    public ResponseEntity<List<ApprovalWorkflow>> getAllWorkflows(
            @RequestParam(required = false) ApprovalStatus status) {
        List<ApprovalWorkflow> workflows;
        if (status != null) {
            workflows = workflowService.getWorkflowsByStatus(status);
        } else {
            workflows = workflowService.getAllWorkflows();
        }
        return ResponseEntity.ok(workflows);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ApprovalWorkflow> getWorkflow(@PathVariable Long id) {
        ApprovalWorkflow workflow = workflowService.getWorkflow(id);
        return ResponseEntity.ok(workflow);
    }
    
    @PostMapping("/{workflowId}/steps/{stepId}/approve")
    public ResponseEntity<ApprovalWorkflow> approveStep(
            @PathVariable Long workflowId,
            @PathVariable Long stepId,
            @RequestBody ApprovalAction action) {
        ApprovalWorkflow workflow = workflowService.approveStep(workflowId, stepId, action.getComments());
        return ResponseEntity.ok(workflow);
    }
    
    @PostMapping("/{workflowId}/steps/{stepId}/reject")
    public ResponseEntity<ApprovalWorkflow> rejectStep(
            @PathVariable Long workflowId,
            @PathVariable Long stepId,
            @RequestBody ApprovalAction action) {
        ApprovalWorkflow workflow = workflowService.rejectStep(workflowId, stepId, action.getComments());
        return ResponseEntity.ok(workflow);
    }
    
    @GetMapping("/pending")
    public ResponseEntity<List<ApprovalWorkflow>> getPendingForApprover(
            @RequestParam String approverEmail) {
        List<ApprovalWorkflow> workflows = workflowService.getPendingWorkflowsForApprover(approverEmail);
        return ResponseEntity.ok(workflows);
    }
    
    @Data
    static class ApprovalAction {
        private String comments;
    }
}
