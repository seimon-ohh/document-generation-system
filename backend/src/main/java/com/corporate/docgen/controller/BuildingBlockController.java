package com.corporate.docgen.controller;

import com.corporate.docgen.domain.buildingblock.BuildingBlock;
import com.corporate.docgen.domain.template.BlockType;
import com.corporate.docgen.service.BuildingBlockService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/building-blocks")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class BuildingBlockController {
    
    private final BuildingBlockService service;
    
    @PostMapping
    public ResponseEntity<BuildingBlock> createBlock(@RequestBody BuildingBlock block) {
        BuildingBlock created = service.createBlock(block);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
    
    @GetMapping
    public ResponseEntity<List<BuildingBlock>> getAllBlocks(
            @RequestParam(required = false) BlockType type,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String search) {
        
        List<BuildingBlock> blocks;
        if (type != null) {
            blocks = service.getBlocksByType(type);
        } else if (category != null) {
            blocks = service.getBlocksByCategory(category);
        } else if (search != null) {
            blocks = service.searchBlocks(search);
        } else {
            blocks = service.getAllBlocks();
        }
        
        return ResponseEntity.ok(blocks);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<BuildingBlock> getBlock(@PathVariable Long id) {
        BuildingBlock block = service.getBlock(id);
        return ResponseEntity.ok(block);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<BuildingBlock> updateBlock(
            @PathVariable Long id,
            @RequestBody BuildingBlock block) {
        BuildingBlock updated = service.updateBlock(id, block);
        return ResponseEntity.ok(updated);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBlock(@PathVariable Long id) {
        service.deleteBlock(id);
        return ResponseEntity.noContent().build();
    }
    
    @PostMapping("/{id}/increment-usage")
    public ResponseEntity<Void> incrementUsage(@PathVariable Long id) {
        service.incrementUsage(id);
        return ResponseEntity.ok().build();
    }
}
