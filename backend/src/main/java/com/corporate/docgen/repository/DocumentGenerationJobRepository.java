package com.corporate.docgen.repository;

import com.corporate.docgen.domain.generation.DocumentGenerationJob;
import com.corporate.docgen.domain.generation.JobStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DocumentGenerationJobRepository extends JpaRepository<DocumentGenerationJob, Long> {
    List<DocumentGenerationJob> findByRequestedBy(String requestedBy);
    List<DocumentGenerationJob> findByStatus(JobStatus status);
    List<DocumentGenerationJob> findByTemplateId(Long templateId);
}
