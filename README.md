# Document Generation System - PoC

A professional document generation system for corporate environments that enables mass document creation from templates with approval workflows.

## Features

### 1. Template Editor
- Drag-and-drop template builder with building blocks
- Support for text, headings, images, data fields, tables, and layout blocks
- Data binding to Product Information Management (PIM) system
- Save and share templates (private, team, organization, public)
- Template versioning and duplication

### 2. Building Block Library
- Pre-built reusable components (headers, footers, legal disclaimers)
- Custom building blocks with styling
- Categorized and searchable library
- Usage tracking

### 3. Mass Document Generation
- Select template and products for batch generation
- Generate documents (PDF, Word, Excel) for multiple materials
- Kafka integration for real-time product data
- Background job processing with progress tracking

### 4. Approval Workflow
- Configurable multi-step approval process
- Role-based approvers (Supervisor, Quality Manager, etc.)
- Approve/reject with comments
- Audit trail for compliance

## Technology Stack

### Backend
- **Spring Boot 3.2** - Main framework
- **Spring Cloud Stream** - Kafka integration
- **Spring Data JPA** - Data persistence
- **H2 Database** - In-memory database for PoC
- **Apache POI** - Excel document generation
- **iText 7** - PDF generation
- **Lombok** - Code reduction

### Frontend
- **React 18** - UI framework
- **Material-UI (MUI)** - Component library
- **@dnd-kit** - Drag-and-drop functionality
- **Axios** - HTTP client
- **React Router** - Navigation

## Project Structure

```
document-generation-system/
├── backend/
│   └── src/main/java/com/corporate/docgen/
│       ├── domain/              # Domain entities
│       │   ├── template/        # Template and blocks
│       │   ├── buildingblock/   # Reusable building blocks
│       │   ├── approval/        # Approval workflows
│       │   └── generation/      # Document generation jobs
│       ├── repository/          # Data access layer
│       ├── service/             # Business logic
│       ├── controller/          # REST API endpoints
│       ├── kafka/               # Event streaming
│       └── data/                # Dummy data initialization
└── frontend/
    └── src/
        ├── components/          # React components
        │   ├── layout/          # App layout
        │   └── editor/          # Template editor components
        ├── pages/               # Main pages
        ├── services/            # API integration
        └── App.js              # Main app component
```

## Getting Started

### Prerequisites
- Java 17+
- Node.js 18+
- Maven 3.8+
- (Optional) Kafka for event streaming

### Backend Setup

1. Navigate to the backend directory:
```bash
cd backend
```

2. Build and run the Spring Boot application:
```bash
mvn clean install
mvn spring-boot:run
```

The backend will start on `http://localhost:8080`

3. Access H2 Console (optional):
- URL: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:docgen`
- Username: `sa`
- Password: (leave empty)

### Frontend Setup

1. Navigate to the frontend directory:
```bash
cd frontend
```

2. Install dependencies:
```bash
npm install
```

3. Start the development server:
```bash
npm start
```

The frontend will start on `http://localhost:3000`

## Usage

### Creating a Template

1. Navigate to **Templates** in the sidebar
2. Click **New Template**
3. Fill in template details (name, type, description)
4. Drag building blocks from the palette to the canvas
5. Configure each block's properties (content, data binding, styling)
6. Click **Save Template**

### Mass Document Generation

1. Navigate to **Mass Generation**
2. Select a template from the dropdown
3. Select products to generate documents for
4. Review the generation summary
5. Click **Submit for Approval**
6. The request will enter the approval workflow

### Approving Documents

1. Navigate to **Approvals**
2. View pending approval workflows
3. Click **Review** on a workflow
4. Add comments (optional)
5. Click **Approve** or **Reject**
6. Once all steps are approved, documents will be generated

## API Endpoints

### Templates
- `GET /api/templates` - Get all templates
- `POST /api/templates` - Create template
- `GET /api/templates/{id}` - Get template by ID
- `PUT /api/templates/{id}` - Update template
- `DELETE /api/templates/{id}` - Delete template
- `POST /api/templates/{id}/duplicate` - Duplicate template

### Building Blocks
- `GET /api/building-blocks` - Get all building blocks
- `POST /api/building-blocks` - Create building block
- `GET /api/building-blocks/{id}` - Get building block by ID
- `PUT /api/building-blocks/{id}` - Update building block
- `DELETE /api/building-blocks/{id}` - Delete building block

### Products (Dummy Data)
- `GET /api/products` - Get all products
- `GET /api/products/{id}` - Get product by ID
- `POST /api/products/batch` - Get products by IDs

### Approvals
- `GET /api/approvals` - Get all approval workflows
- `POST /api/approvals` - Create approval workflow
- `GET /api/approvals/{id}` - Get workflow by ID
- `POST /api/approvals/{workflowId}/steps/{stepId}/approve` - Approve step
- `POST /api/approvals/{workflowId}/steps/{stepId}/reject` - Reject step

### Document Generation
- `GET /api/generation/jobs` - Get all generation jobs
- `POST /api/generation/jobs` - Create generation job
- `GET /api/generation/jobs/{id}` - Get job by ID

## Dummy Data

The system comes with pre-populated dummy data:

### Building Blocks
- Company Header
- Document Title
- Legal Disclaimer
- Product Name Field
- CAS Number Field
- Safety Information Table
- Section Divider
- Page Break
- GHS Hazard Symbols Section

### Products
- Sodium Chloride (PROD-001)
- Acetone (PROD-002)
- Sulfuric Acid (PROD-003)
- Ethanol (PROD-004)
- Calcium Carbonate (PROD-005)

## Configuration

### Backend Configuration (`application.yml`)

```yaml
spring:
  application:
    name: document-generation-system
  
  cloud:
    stream:
      kafka:
        binder:
          brokers: localhost:9092
      bindings:
        productEvents-in-0:
          destination: product-events
        documentGenerated-out-0:
          destination: document-generated

document-generation:
  storage:
    templates-path: ./storage/templates
    documents-path: ./storage/documents
    blocks-path: ./storage/blocks
  approval:
    enabled: true
    default-approver: supervisor@company.com
```

## Future Enhancements

- [ ] User authentication and authorization
- [ ] Real database (PostgreSQL)
- [ ] File upload for images and logos
- [ ] Advanced styling options
- [ ] Document preview before generation
- [ ] Email notifications for approvals
- [ ] Document versioning and history
- [ ] Export templates as JSON
- [ ] Import templates
- [ ] Advanced search and filtering
- [ ] Analytics dashboard
- [ ] Multi-language support
- [ ] Cloud storage integration (S3, Azure Blob)

## License

This is a Proof of Concept for internal use.
