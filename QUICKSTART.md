# Quick Start Guide

## Prerequisites

Before running the application, ensure you have:

- **Java 17 or higher** - Check with `java -version`
- **Maven 3.8+** - Check with `mvn -version`
- **Node.js 18+** - Check with `node -version`
- **npm** - Check with `npm -version`

## Running the Application

### Option 1: Using Helper Scripts (Recommended)

Make the scripts executable:
```bash
chmod +x start-backend.sh start-frontend.sh
```

**Terminal 1 - Start Backend:**
```bash
./start-backend.sh
```

**Terminal 2 - Start Frontend:**
```bash
./start-frontend.sh
```

### Option 2: Manual Start

**Terminal 1 - Backend:**
```bash
cd backend
mvn clean install
mvn spring-boot:run
```

**Terminal 2 - Frontend:**
```bash
cd frontend
npm install
npm start
```

## Access the Application

- **Frontend (Main App):** http://localhost:3000
- **Backend API:** http://localhost:8080/api
- **H2 Database Console:** http://localhost:8080/h2-console
  - JDBC URL: `jdbc:h2:mem:docgen`
  - Username: `sa`
  - Password: (leave empty)

## First Steps

### 1. Explore Pre-loaded Building Blocks

The system comes with pre-loaded building blocks:
- Company headers
- Product data fields (CAS number, name, description)
- Safety information tables
- Dividers and page breaks

### 2. Create Your First Template

1. Click **"Templates"** in the sidebar
2. Click **"New Template"** button
3. Enter template details:
   - Name: "My First Safety Data Sheet"
   - Type: PDF
   - Visibility: Private
4. Drag building blocks from the left palette to the canvas
5. Click on each block to configure its properties
6. Click **"Save Template"**

### 3. Test Mass Document Generation

1. Click **"Mass Generation"** in the sidebar
2. Select your template from the dropdown
3. Select one or more products (5 dummy products available)
4. Review the summary
5. Click **"Submit for Approval"**

### 4. Process Approval Workflow

1. Click **"Approvals"** in the sidebar
2. Find your pending approval request
3. Click **"Review"**
4. Add comments (optional)
5. Click **"Approve"**
6. Documents will be generated automatically

## Sample Template Ideas

### Safety Data Sheet Template
1. Company Header (building block)
2. Document Title: "Safety Data Sheet"
3. Product Name Field (data binding: product.name)
4. CAS Number Field (data binding: product.casNumber)
5. Product Description (data binding: product.description)
6. Safety Information Table (data binding: product.safetyInfo)
7. Legal Disclaimer (building block)

### Product Information Sheet
1. Company Header
2. Heading: "Product Information"
3. Two-Column Layout
   - Left: Product Name, CAS Number, Formula
   - Right: Manufacturer, Category
4. Divider
5. Product Description
6. Physical Properties Table

## Available Dummy Products

1. **Sodium Chloride** (PROD-001) - Non-hazardous salt
2. **Acetone** (PROD-002) - Flammable solvent
3. **Sulfuric Acid** (PROD-003) - Corrosive acid
4. **Ethanol** (PROD-004) - Flammable alcohol
5. **Calcium Carbonate** (PROD-005) - Non-hazardous mineral

## Data Binding Reference

Use these data bindings in Data Field blocks:

- `product.name` - Product name
- `product.casNumber` - CAS registry number
- `product.description` - Product description
- `product.category` - Product category
- `product.manufacturer` - Manufacturer name
- `product.formula` - Chemical formula
- `product.molecularWeight` - Molecular weight
- `product.physicalState` - Physical state (solid, liquid, gas)
- `product.safetyInfo` - Safety information table (use with Data Table block)

## Generated Documents Location

Documents are generated in:
```
backend/storage/documents/
```

File naming format:
```
{TemplateName}_{ProductID}_{Timestamp}.pdf
```

Example:
```
Safety_Data_Sheet_PROD-001_20240205_143022.pdf
```

## Troubleshooting

### Backend won't start
- Check if port 8080 is already in use: `lsof -i :8080`
- Verify Java version: `java -version` (need 17+)
- Check Maven: `mvn -version`

### Frontend won't start
- Check if port 3000 is already in use: `lsof -i :3000`
- Delete `node_modules` and reinstall: `rm -rf node_modules && npm install`
- Clear npm cache: `npm cache clean --force`

### Can't connect to backend from frontend
- Ensure backend is running on port 8080
- Check browser console for CORS errors
- Verify proxy configuration in `frontend/package.json`

### Documents not generating
- Check `backend/storage/documents/` directory exists
- Review backend logs for errors
- Verify template has at least one block

## Next Steps

1. **Customize Building Blocks:** Create your own reusable components
2. **Add More Products:** Extend the dummy data service
3. **Experiment with Layouts:** Try two-column and three-column layouts
4. **Test Approval Workflows:** Create workflows with multiple steps
5. **Review Generated PDFs:** Check the output in `backend/storage/documents/`

## Need Help?

- Check the main `README.md` for detailed documentation
- Review API endpoints documentation
- Examine backend logs for detailed error messages
- Use H2 Console to inspect database state

## Development Tips

### Hot Reload
- Frontend: Changes auto-reload (React Fast Refresh)
- Backend: Restart Spring Boot after code changes

### API Testing
Use curl or Postman to test endpoints:

```bash
# Get all templates
curl http://localhost:8080/api/templates

# Get all products
curl http://localhost:8080/api/products

# Get all building blocks
curl http://localhost:8080/api/building-blocks
```

### Database Inspection
Access H2 Console to view:
- Templates and template blocks
- Building blocks
- Approval workflows
- Document generation jobs

---

**Happy Document Generating!** 🚀
