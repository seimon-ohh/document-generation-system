package com.corporate.docgen.service;

import com.corporate.docgen.domain.buildingblock.BuildingBlock;
import com.corporate.docgen.domain.template.BlockType;
import com.corporate.docgen.domain.template.VisibilityScope;
import com.corporate.docgen.repository.BuildingBlockRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class BuildingBlockService {
    
    private final BuildingBlockRepository repository;
    
    @Transactional
    public BuildingBlock createBlock(BuildingBlock block) {
        log.info("Creating building block: {}", block.getName());
        return repository.save(block);
    }
    
    public List<BuildingBlock> getAllBlocks() {
        return repository.findAll();
    }
    
    public BuildingBlock getBlock(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Building block not found: " + id));
    }
    
    public List<BuildingBlock> getBlocksByType(BlockType type) {
        return repository.findByType(type);
    }
    
    public List<BuildingBlock> getBlocksByCategory(String category) {
        return repository.findByCategory(category);
    }
    
    public List<BuildingBlock> searchBlocks(String query) {
        return repository.findByNameContainingIgnoreCase(query);
    }
    
    @Transactional
    public BuildingBlock updateBlock(Long id, BuildingBlock block) {
        log.info("Updating building block: {}", id);
        BuildingBlock existing = getBlock(id);
        
        existing.setName(block.getName());
        existing.setDescription(block.getDescription());
        existing.setType(block.getType());
        existing.setCategory(block.getCategory());
        existing.setContent(block.getContent());
        existing.setConfiguration(block.getConfiguration());
        existing.setStyling(block.getStyling());
        existing.setTags(block.getTags());
        
        return repository.save(existing);
    }
    
    @Transactional
    public void deleteBlock(Long id) {
        log.info("Deleting building block: {}", id);
        repository.deleteById(id);
    }
    
    @Transactional
    public void incrementUsage(Long id) {
        BuildingBlock block = getBlock(id);
        block.setUsageCount(block.getUsageCount() + 1);
        repository.save(block);
    }
}
