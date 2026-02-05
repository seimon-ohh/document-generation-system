package com.corporate.docgen.service;

import com.corporate.docgen.data.DummyProduct;
import com.corporate.docgen.domain.generation.DocumentGenerationJob;
import com.corporate.docgen.domain.generation.JobStatus;
import com.corporate.docgen.domain.template.Template;
import com.corporate.docgen.domain.template.TemplateBlock;
import com.corporate.docgen.kafka.DocumentGeneratedEvent;
import com.corporate.docgen.kafka.EventPublisher;
import com.corporate.docgen.repository.DocumentGenerationJobRepository;
import com.corporate.docgen.repository.TemplateRepository;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.io.File;
import java.io.FileOutputStream;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class DocumentGenerationService {
    
    private final DocumentGenerationJobRepository jobRepository;
    private final TemplateRepository templateRepository;
    private final DummyProductService productService;
    private final EventPublisher eventPublisher;
    
    @Value("${document-generation.storage.documents-path:./storage/documents}")
    private String documentsPath;
    
    @Transactional
    public DocumentGenerationJob createJob(DocumentGenerationJob job) {
        log.info("Creating document generation job for template: {}", job.getTemplateId());
        job.setStatus(JobStatus.QUEUED);
        return jobRepository.save(job);
    }
    
    @Async
    @Transactional
    public void processJob(Long jobId) {
        log.info("Processing document generation job: {}", jobId);
        
        DocumentGenerationJob job = jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found: " + jobId));
        
        try {
            job.setStatus(JobStatus.PROCESSING);
            job.setStartedAt(LocalDateTime.now());
            jobRepository.save(job);
            
            Template template = templateRepository.findById(job.getTemplateId())
                    .orElseThrow(() -> new RuntimeException("Template not found: " + job.getTemplateId()));
            
            // Parse product IDs
            List<String> productIds = parseProductIds(job.getProductIds());
            job.setTotalDocuments(productIds.size());
            jobRepository.save(job);
            
            // Generate documents for each product
            for (String productId : productIds) {
                try {
                    generateDocument(job, template, productId);
                    job.setProcessedDocuments(job.getProcessedDocuments() + 1);
                    job.setSuccessfulDocuments(job.getSuccessfulDocuments() + 1);
                } catch (Exception e) {
                    log.error("Error generating document for product: " + productId, e);
                    job.setFailedDocuments(job.getFailedDocuments() + 1);
                    appendErrorLog(job, productId, e.getMessage());
                }
                jobRepository.save(job);
            }
            
            job.setStatus(JobStatus.COMPLETED);
            job.setCompletedAt(LocalDateTime.now());
            log.info("Job completed: {} - Success: {}, Failed: {}", 
                    jobId, job.getSuccessfulDocuments(), job.getFailedDocuments());
            
        } catch (Exception e) {
            log.error("Job failed: " + jobId, e);
            job.setStatus(JobStatus.FAILED);
            job.setErrorLog(e.getMessage());
        } finally {
            jobRepository.save(job);
        }
    }
    
    private void generateDocument(DocumentGenerationJob job, Template template, String productId) 
            throws Exception {
        log.info("Generating document for product: {}", productId);
        
        DummyProduct product = productService.getProductById(productId);
        if (product == null) {
            throw new RuntimeException("Product not found: " + productId);
        }
        
        // Create output directory if it doesn't exist
        File outputDir = new File(documentsPath);
        if (!outputDir.exists()) {
            outputDir.mkdirs();
        }
        
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        String fileName = String.format("%s_%s_%s.pdf", 
                template.getName().replaceAll(" ", "_"), 
                product.getId(), 
                timestamp);
        String outputPath = documentsPath + "/" + fileName;
        
        // Generate PDF using iText
        PdfWriter writer = new PdfWriter(new FileOutputStream(outputPath));
        PdfDocument pdfDoc = new PdfDocument(writer);
        Document document = new Document(pdfDoc);
        
        // Process template blocks
        for (TemplateBlock block : template.getBlocks()) {
            renderBlock(document, block, product);
        }
        
        document.close();
        log.info("Document generated: {}", outputPath);
        
        // Publish event
        DocumentGeneratedEvent event = DocumentGeneratedEvent.builder()
                .eventId(UUID.randomUUID().toString())
                .jobId(job.getId())
                .documentId(fileName)
                .productId(productId)
                .documentPath(outputPath)
                .templateName(template.getName())
                .generatedAt(LocalDateTime.now())
                .status("SUCCESS")
                .build();
        eventPublisher.publishDocumentGeneratedEvent(event);
    }
    
    private void renderBlock(Document document, TemplateBlock block, DummyProduct product) {
        switch (block.getType()) {
            case HEADING:
                document.add(new Paragraph(block.getContent())
                        .setFontSize(18)
                        .setBold());
                break;
            
            case TEXT:
                document.add(new Paragraph(block.getContent()));
                break;
            
            case DATA_FIELD:
                String value = resolveDataBinding(block.getDataBinding(), product);
                document.add(new Paragraph(value));
                break;
            
            case DATA_TABLE:
                renderDataTable(document, block, product);
                break;
            
            case DIVIDER:
                document.add(new Paragraph("\n"));
                break;
            
            case PAGE_BREAK:
                document.add(new Paragraph().setPageNumber(document.getPdfDocument().getNumberOfPages() + 1));
                break;
            
            default:
                log.warn("Unsupported block type: {}", block.getType());
        }
    }
    
    private String resolveDataBinding(String binding, DummyProduct product) {
        if (binding == null || binding.isEmpty()) {
            return "";
        }
        
        // Simple property resolution
        if (binding.equals("product.name")) return product.getName();
        if (binding.equals("product.casNumber")) return product.getCasNumber();
        if (binding.equals("product.description")) return product.getDescription();
        if (binding.equals("product.category")) return product.getCategory();
        if (binding.equals("product.manufacturer")) return product.getManufacturer();
        if (binding.equals("product.formula")) return product.getFormula();
        if (binding.equals("product.molecularWeight")) return String.valueOf(product.getMolecularWeight());
        if (binding.equals("product.physicalState")) return product.getPhysicalState();
        
        return "[" + binding + "]";
    }
    
    private void renderDataTable(Document document, TemplateBlock block, DummyProduct product) {
        if (product.getSafetyInfo() == null || product.getSafetyInfo().isEmpty()) {
            return;
        }
        
        Table table = new Table(3);
        table.addCell("Property");
        table.addCell("Value");
        table.addCell("Notes");
        
        for (Map<String, String> row : product.getSafetyInfo()) {
            table.addCell(row.getOrDefault("property", ""));
            table.addCell(row.getOrDefault("value", ""));
            table.addCell(row.getOrDefault("notes", ""));
        }
        
        document.add(table);
    }
    
    private List<String> parseProductIds(String productIdsJson) {
        // Simple JSON array parsing - in real app use Jackson
        String cleaned = productIdsJson.replace("[", "").replace("]", "")
                .replace("\"", "").replace(" ", "");
        return List.of(cleaned.split(","));
    }
    
    private void appendErrorLog(DocumentGenerationJob job, String productId, String error) {
        String currentLog = job.getErrorLog() != null ? job.getErrorLog() : "";
        String newLog = currentLog + "\n[" + productId + "] " + error;
        job.setErrorLog(newLog);
    }
    
    public List<DocumentGenerationJob> getAllJobs() {
        return jobRepository.findAll();
    }
    
    public DocumentGenerationJob getJob(Long id) {
        return jobRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Job not found: " + id));
    }
    
    public List<DocumentGenerationJob> getJobsByStatus(JobStatus status) {
        return jobRepository.findByStatus(status);
    }
}
