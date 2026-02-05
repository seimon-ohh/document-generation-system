package com.corporate.docgen.controller;

import com.corporate.docgen.domain.generation.DocumentGenerationJob;
import com.corporate.docgen.domain.generation.JobStatus;
import com.corporate.docgen.service.DocumentGenerationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/generation/jobs")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class DocumentGenerationController {
    
    private final DocumentGenerationService generationService;
    
    @PostMapping
    public ResponseEntity<DocumentGenerationJob> createJob(@RequestBody DocumentGenerationJob job) {
        DocumentGenerationJob created = generationService.createJob(job);
        // Start processing asynchronously
        generationService.processJob(created.getId());
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
    
    @GetMapping
    public ResponseEntity<List<DocumentGenerationJob>> getAllJobs(
            @RequestParam(required = false) JobStatus status) {
        List<DocumentGenerationJob> jobs;
        if (status != null) {
            jobs = generationService.getJobsByStatus(status);
        } else {
            jobs = generationService.getAllJobs();
        }
        return ResponseEntity.ok(jobs);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<DocumentGenerationJob> getJob(@PathVariable Long id) {
        DocumentGenerationJob job = generationService.getJob(id);
        return ResponseEntity.ok(job);
    }
}
