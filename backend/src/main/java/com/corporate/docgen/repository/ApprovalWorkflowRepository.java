package com.corporate.docgen.repository;

import com.corporate.docgen.domain.approval.ApprovalStatus;
import com.corporate.docgen.domain.approval.ApprovalWorkflow;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ApprovalWorkflowRepository extends JpaRepository<ApprovalWorkflow, Long> {
    List<ApprovalWorkflow> findByRequestedBy(String requestedBy);
    List<ApprovalWorkflow> findByStatus(ApprovalStatus status);
    
    @Query("SELECT w FROM ApprovalWorkflow w JOIN w.steps s WHERE s.approverEmail = :approverEmail AND s.status = :status")
    List<ApprovalWorkflow> findPendingWorkflowsForApprover(String approverEmail, ApprovalStatus status);
}
