# System Architecture

## Overview

The Document Generation System is built using a modern, enterprise-grade architecture with clear separation of concerns between frontend and backend.

## Architecture Diagram

```
┌─────────────────────────────────────────────────────────────────┐
│                         Frontend (React)                         │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────────────┐  │
│  │  Template    │  │   Document   │  │     Approval         │  │
│  │   Editor     │  │  Generation  │  │    Workflows         │  │
│  └──────────────┘  └──────────────┘  └──────────────────────┘  │
│                           │                                      │
│                      REST API (Axios)                            │
└───────────────────────────┼──────────────────────────────────────┘
                            │
┌───────────────────────────┼──────────────────────────────────────┐
│                    Backend (Spring Boot)                         │
│  ┌─────────────────────────────────────────────────────────┐    │
│  │                   REST Controllers                       │    │
│  │  Template │ BuildingBlock │ Approval │ Generation       │    │
│  └──────────────────────┬──────────────────────────────────┘    │
│                         │                                        │
│  ┌──────────────────────┴──────────────────────────────────┐    │
│  │                   Service Layer                          │    │
│  │  Template │ BuildingBlock │ Approval │ DocumentGen      │    │
│  └──────────────────────┬──────────────────────────────────┘    │
│                         │                                        │
│  ┌──────────────────────┴──────────────────────────────────┐    │
│  │                   Repository Layer                       │    │
│  │  JPA Repositories (Spring Data)                          │    │
│  └──────────────────────┬──────────────────────────────────┘    │
│                         │                                        │
│  ┌──────────────────────┴──────────────────────────────────┐    │
│  │                   Domain Entities                        │    │
│  │  Template │ Block │ Approval │ Job │ BuildingBlock      │    │
│  └─────────────────────────────────────────────────────────┘    │
│                                                                  │
│  ┌─────────────────────────────────────────────────────────┐    │
│  │              Kafka Event Processing                      │    │
│  │  Product Events (In) → Document Generated (Out)          │    │
│  └─────────────────────────────────────────────────────────┘    │
│                                                                  │
│  ┌─────────────────────────────────────────────────────────┐    │
│  │              Document Generation Engine                  │    │
│  │  Apache POI (Excel) │ iText (PDF) │ Apache POI (Word)   │    │
│  └─────────────────────────────────────────────────────────┘    │
└──────────────────────────────────────────────────────────────────┘
                            │
┌───────────────────────────┼──────────────────────────────────────┐
│                External Systems                                  │
│  ┌──────────────────┐  ┌──────────────────┐                     │
│  │  Kafka Cluster   │  │  PIM System      │                     │
│  │  (Event Broker)  │  │  (Product Data)  │                     │
│  └──────────────────┘  └──────────────────┘                     │
└──────────────────────────────────────────────────────────────────┘
```

## Component Details

### Frontend Architecture

#### Core Technologies
- **React 18**: Component-based UI library
- **Material-UI (MUI)**: Professional UI component library
- **@dnd-kit**: Modern drag-and-drop library for template builder
- **React Router**: Client-side routing
- **Axios**: HTTP client for API communication

#### Key Components

1. **Template Editor** (`TemplateEditor.js`)
   - Main editing interface
   - Integrates BuildingBlockPalette, TemplateCanvas, and BlockPropertiesPanel
   - Manages template state and drag-and-drop operations

2. **Building Block Palette** (`BuildingBlockPalette.js`)
   - Displays available building blocks
   - Categorized view (Basic, Data, Layout, Saved)
   - Search functionality

3. **Template Canvas** (`TemplateCanvas.js`)
   - Drag-and-drop target area
   - Renders block previews
   - Handles block ordering with @dnd-kit/sortable

4. **Block Properties Panel** (`BlockPropertiesPanel.js`)
   - Displays selected block properties
   - Allows editing content, data bindings, styling
   - Real-time updates

5. **Document Generation** (`DocumentGeneration.js`)
   - Template selection
   - Product selection (batch mode)
   - Generation summary and submission

6. **Approval Workflows** (`ApprovalWorkflows.js`)
   - Displays pending approvals
   - Review interface with approve/reject actions
   - Workflow progress visualization

### Backend Architecture

#### Core Technologies
- **Spring Boot 3.2**: Application framework
- **Spring Cloud Stream**: Kafka integration
- **Spring Data JPA**: Data persistence
- **H2**: In-memory database (PoC)
- **iText 7**: PDF generation
- **Apache POI**: Excel/Word generation
- **Lombok**: Code simplification

#### Layered Architecture

1. **Controller Layer** (`controller/`)
   - REST API endpoints
   - Request validation
   - Response formatting
   - CORS configuration

2. **Service Layer** (`service/`)
   - Business logic
   - Transaction management
   - Orchestration between components
   - Async processing

3. **Repository Layer** (`repository/`)
   - Data access
   - JPA repositories
   - Custom queries
   - Entity management

4. **Domain Layer** (`domain/`)
   - JPA entities
   - Domain models
   - Enumerations
   - Relationships

5. **Kafka Integration** (`kafka/`)
   - Event listeners (consumers)
   - Event publishers (producers)
   - Event models

#### Key Services

1. **TemplateService**
   - CRUD operations for templates
   - Template versioning
   - Template duplication
   - Access control

2. **BuildingBlockService**
   - Manage reusable building blocks
   - Usage tracking
   - Search and filtering

3. **ApprovalWorkflowService**
   - Create approval workflows
   - Approve/reject steps
   - Multi-step orchestration
   - Status tracking

4. **DocumentGenerationService**
   - Async document generation
   - Template rendering
   - Data binding resolution
   - PDF/Word/Excel creation
   - Event publishing

5. **DummyProductService**
   - Mock PIM data
   - Product CRUD operations
   - Batch retrieval

## Data Flow

### Template Creation Flow

```
User → React UI → Template Editor
                    ↓
                Save Button
                    ↓
              POST /api/templates
                    ↓
          TemplateController
                    ↓
           TemplateService
                    ↓
         TemplateRepository
                    ↓
              H2 Database
```

### Document Generation Flow

```
User → Document Generation UI
                ↓
         Select Template & Products
                ↓
         Submit for Approval
                ↓
      POST /api/approvals (Create Workflow)
                ↓
         ApprovalWorkflowService
                ↓
         (Wait for approvals...)
                ↓
   Approve → POST /api/approvals/{id}/steps/{stepId}/approve
                ↓
    All Steps Approved?
                ↓
      POST /api/generation/jobs
                ↓
   DocumentGenerationService (Async)
                ↓
         Load Template + Products
                ↓
      For Each Product:
         - Resolve data bindings
         - Render blocks
         - Generate PDF/Word/Excel
         - Save to filesystem
         - Publish Kafka event
                ↓
         Job Completed
```

### Kafka Event Flow

```
PIM System → Kafka (product-events topic)
                ↓
       ProductEventListener
                ↓
       handleProductEvent()
                ↓
  (Process product update/create/delete)


DocumentGenerationService → Create Document
                ↓
       Publish DocumentGeneratedEvent
                ↓
       EventPublisher
                ↓
    Kafka (document-generated topic)
                ↓
       External Systems (PIM, etc.)
```

## Database Schema

### Core Tables

```sql
-- Templates
CREATE TABLE template (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(255) NOT NULL,
    description TEXT,
    type VARCHAR(50) NOT NULL,  -- PDF, WORD, EXCEL
    scope VARCHAR(50) NOT NULL,  -- PRIVATE, ORGANIZATION, PUBLIC
    created_by VARCHAR(255),
    created_at TIMESTAMP,
    updated_at TIMESTAMP,
    metadata TEXT,
    version INTEGER,
    is_active BOOLEAN
);

-- Template Blocks
CREATE TABLE template_block (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    template_id BIGINT,
    type VARCHAR(50) NOT NULL,
    block_order INTEGER NOT NULL,
    content TEXT,
    configuration TEXT,
    data_binding VARCHAR(255),
    styling TEXT,
    is_required BOOLEAN,
    is_visible BOOLEAN,
    FOREIGN KEY (template_id) REFERENCES template(id)
);

-- Building Blocks (Reusable)
CREATE TABLE building_block (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(255) NOT NULL,
    description TEXT,
    type VARCHAR(50) NOT NULL,
    category VARCHAR(100),
    content TEXT,
    configuration TEXT,
    styling TEXT,
    created_by VARCHAR(255),
    created_at TIMESTAMP,
    scope VARCHAR(50),
    tags VARCHAR(500),
    usage_count INTEGER
);

-- Approval Workflows
CREATE TABLE approval_workflow (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    requested_by VARCHAR(255),
    workflow_type VARCHAR(50),
    status VARCHAR(50),
    template_id BIGINT,
    template_name VARCHAR(255),
    generation_request TEXT,
    total_documents_to_generate INTEGER,
    requested_at TIMESTAMP,
    completed_at TIMESTAMP,
    comments TEXT
);

-- Approval Steps
CREATE TABLE approval_step (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    workflow_id BIGINT,
    step_order INTEGER,
    approver_email VARCHAR(255),
    approver_role VARCHAR(100),
    status VARCHAR(50),
    assigned_at TIMESTAMP,
    reviewed_at TIMESTAMP,
    comments TEXT,
    is_required BOOLEAN,
    FOREIGN KEY (workflow_id) REFERENCES approval_workflow(id)
);

-- Document Generation Jobs
CREATE TABLE document_generation_job (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    template_id BIGINT,
    approval_workflow_id BIGINT,
    status VARCHAR(50),
    requested_by VARCHAR(255),
    requested_at TIMESTAMP,
    started_at TIMESTAMP,
    completed_at TIMESTAMP,
    product_ids TEXT,
    total_documents INTEGER,
    processed_documents INTEGER,
    successful_documents INTEGER,
    failed_documents INTEGER,
    error_log TEXT,
    output_path VARCHAR(500)
);
```

## Security Considerations (Future)

For production deployment, implement:

1. **Authentication & Authorization**
   - OAuth2/OIDC integration
   - JWT tokens
   - Role-based access control (RBAC)

2. **API Security**
   - Rate limiting
   - API key authentication
   - Request validation

3. **Data Security**
   - Encryption at rest
   - Encryption in transit (HTTPS)
   - Sensitive data masking

4. **Audit Logging**
   - User action tracking
   - Document access logs
   - Approval decision audit trail

## Scalability Considerations

### Current PoC Limitations
- Single server deployment
- In-memory H2 database
- Synchronous operations for some flows
- Local file storage

### Production Recommendations

1. **Database**
   - PostgreSQL or Oracle for persistence
   - Connection pooling
   - Read replicas for scaling

2. **File Storage**
   - S3, Azure Blob, or MinIO
   - CDN for document distribution
   - Lifecycle policies for archiving

3. **Processing**
   - Multiple worker instances
   - Job queue (e.g., RabbitMQ, SQS)
   - Distributed job processing

4. **Caching**
   - Redis for template caching
   - Product data caching
   - Session management

5. **Monitoring**
   - Application metrics (Prometheus)
   - Distributed tracing (Jaeger, Zipkin)
   - Log aggregation (ELK stack)

6. **High Availability**
   - Load balancer (nginx, AWS ALB)
   - Auto-scaling groups
   - Multi-AZ deployment

## Best Practices Implemented

1. **Clean Architecture**
   - Layered design
   - Dependency injection
   - Interface-based programming

2. **RESTful API Design**
   - Resource-based URLs
   - Proper HTTP methods
   - Status codes
   - JSON payloads

3. **Error Handling**
   - Centralized exception handling
   - Meaningful error messages
   - Logging

4. **Async Processing**
   - Non-blocking document generation
   - Job status tracking
   - Background processing

5. **Event-Driven Architecture**
   - Kafka integration
   - Loose coupling
   - Scalable message processing

6. **Code Quality**
   - Lombok for boilerplate reduction
   - Consistent naming conventions
   - Comprehensive logging

## Development Workflow

1. **Frontend Development**
   ```bash
   cd frontend
   npm start  # Hot reload enabled
   ```

2. **Backend Development**
   ```bash
   cd backend
   mvn spring-boot:run  # Auto-restart on code changes (with spring-boot-devtools)
   ```

3. **API Testing**
   - Use Postman or curl
   - H2 console for database inspection
   - Backend logs for debugging

4. **Building for Production**
   ```bash
   # Frontend
   cd frontend && npm run build
   
   # Backend
   cd backend && mvn clean package
   ```

## Extension Points

The architecture is designed to be extensible:

1. **New Block Types**: Add to `BlockType` enum and implement rendering logic
2. **New Document Formats**: Add new generation service methods
3. **Custom Workflows**: Extend `ApprovalWorkflowService` with custom logic
4. **Additional Data Sources**: Create new service for external data
5. **Notification System**: Add email/SMS service for approval notifications
6. **Analytics**: Add analytics service for usage tracking
