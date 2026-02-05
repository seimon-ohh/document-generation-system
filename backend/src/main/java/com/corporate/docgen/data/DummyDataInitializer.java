package com.corporate.docgen.data;

import com.corporate.docgen.domain.buildingblock.BuildingBlock;
import com.corporate.docgen.domain.template.BlockType;
import com.corporate.docgen.domain.template.VisibilityScope;
import com.corporate.docgen.repository.BuildingBlockRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class DummyDataInitializer implements CommandLineRunner {
    
    private final BuildingBlockRepository buildingBlockRepository;
    
    @Override
    public void run(String... args) {
        log.info("Initializing dummy data...");
        initializeBuildingBlocks();
        log.info("Dummy data initialization complete!");
    }
    
    private void initializeBuildingBlocks() {
        // Text Blocks
        buildingBlockRepository.save(BuildingBlock.builder()
                .name("Company Header")
                .description("Standard company header with logo and contact info")
                .type(BlockType.HEADER)
                .category("Headers")
                .content("<h1>ACME Corporation</h1><p>123 Business St, Suite 100<br/>City, State 12345<br/>Tel: +1 (555) 123-4567</p>")
                .styling("{\"fontFamily\":\"Arial\",\"fontSize\":12,\"color\":\"#333333\",\"align\":\"center\"}")
                .scope(VisibilityScope.ORGANIZATION)
                .createdBy("admin")
                .tags("header,company,branding")
                .usageCount(0)
                .build());
        
        buildingBlockRepository.save(BuildingBlock.builder()
                .name("Document Title")
                .description("Standard document title format")
                .type(BlockType.HEADING)
                .category("Titles")
                .content("Safety Data Sheet")
                .styling("{\"fontFamily\":\"Arial\",\"fontSize\":20,\"bold\":true,\"color\":\"#000000\",\"align\":\"center\"}")
                .scope(VisibilityScope.ORGANIZATION)
                .createdBy("admin")
                .tags("title,heading")
                .usageCount(0)
                .build());
        
        buildingBlockRepository.save(BuildingBlock.builder()
                .name("Legal Disclaimer")
                .description("Standard legal disclaimer text")
                .type(BlockType.TEXT)
                .category("Legal")
                .content("This document contains confidential information. Distribution is restricted to authorized personnel only. All information is provided as-is without warranty.")
                .styling("{\"fontFamily\":\"Arial\",\"fontSize\":8,\"color\":\"#666666\",\"align\":\"justify\",\"italic\":true}")
                .scope(VisibilityScope.ORGANIZATION)
                .createdBy("legal")
                .tags("legal,disclaimer,footer")
                .usageCount(0)
                .build());
        
        // Data Field Blocks
        BuildingBlock productNameBlock = BuildingBlock.builder()
                .name("Product Name Field")
                .description("Displays product name from PIM")
                .type(BlockType.DATA_FIELD)
                .category("Product Data")
                .content("")
                .configuration("{\"dataBinding\":\"product.name\"}")
                .styling("{\"fontFamily\":\"Arial\",\"fontSize\":14,\"bold\":true}")
                .scope(VisibilityScope.ORGANIZATION)
                .createdBy("admin")
                .tags("product,data,name")
                .usageCount(0)
                .build();
        buildingBlockRepository.save(productNameBlock);
        
        BuildingBlock casNumberBlock = BuildingBlock.builder()
                .name("CAS Number Field")
                .description("Displays CAS registry number")
                .type(BlockType.DATA_FIELD)
                .category("Product Data")
                .content("")
                .configuration("{\"dataBinding\":\"product.casNumber\"}")
                .styling("{\"fontFamily\":\"Arial\",\"fontSize\":12}")
                .scope(VisibilityScope.ORGANIZATION)
                .createdBy("admin")
                .tags("product,data,cas,chemical")
                .usageCount(0)
                .build();
        buildingBlockRepository.save(casNumberBlock);
        
        BuildingBlock productDescBlock = BuildingBlock.builder()
                .name("Product Description")
                .description("Displays product description")
                .type(BlockType.DATA_FIELD)
                .category("Product Data")
                .content("")
                .configuration("{\"dataBinding\":\"product.description\"}")
                .styling("{\"fontFamily\":\"Arial\",\"fontSize\":11,\"align\":\"justify\"}")
                .scope(VisibilityScope.ORGANIZATION)
                .createdBy("admin")
                .tags("product,data,description")
                .usageCount(0)
                .build();
        buildingBlockRepository.save(productDescBlock);
        
        // Table Blocks
        buildingBlockRepository.save(BuildingBlock.builder()
                .name("Safety Information Table")
                .description("Standard safety information table")
                .type(BlockType.DATA_TABLE)
                .category("Tables")
                .content("")
                .configuration("{\"columns\":[{\"header\":\"Property\",\"field\":\"property\"},{\"header\":\"Value\",\"field\":\"value\"},{\"header\":\"Notes\",\"field\":\"notes\"}],\"dataBinding\":\"product.safetyInfo\"}")
                .styling("{\"borderColor\":\"#000000\",\"headerBg\":\"#E0E0E0\",\"fontSize\":10}")
                .scope(VisibilityScope.ORGANIZATION)
                .createdBy("admin")
                .tags("safety,table,data")
                .usageCount(0)
                .build());
        
        // Layout Blocks
        buildingBlockRepository.save(BuildingBlock.builder()
                .name("Section Divider")
                .description("Visual section divider")
                .type(BlockType.DIVIDER)
                .category("Layout")
                .content("")
                .styling("{\"thickness\":2,\"color\":\"#CCCCCC\",\"margin\":10}")
                .scope(VisibilityScope.ORGANIZATION)
                .createdBy("admin")
                .tags("layout,divider,section")
                .usageCount(0)
                .build());
        
        buildingBlockRepository.save(BuildingBlock.builder()
                .name("Page Break")
                .description("Insert page break")
                .type(BlockType.PAGE_BREAK)
                .category("Layout")
                .content("")
                .scope(VisibilityScope.ORGANIZATION)
                .createdBy("admin")
                .tags("layout,page,break")
                .usageCount(0)
                .build());
        
        // Regulatory Blocks
        buildingBlockRepository.save(BuildingBlock.builder()
                .name("GHS Hazard Symbols Section")
                .description("Section for displaying GHS hazard pictograms")
                .type(BlockType.SECTION)
                .category("Regulatory")
                .content("<h3>Hazard Identification</h3>")
                .configuration("{\"showIf\":\"product.hasHazards\"}")
                .styling("{\"backgroundColor\":\"#FFF9E6\",\"padding\":10,\"border\":\"1px solid #FFA500\"}")
                .scope(VisibilityScope.ORGANIZATION)
                .createdBy("regulatory")
                .tags("regulatory,ghs,hazard,safety")
                .usageCount(0)
                .build());
        
        log.info("Created {} building blocks", buildingBlockRepository.count());
    }
}
