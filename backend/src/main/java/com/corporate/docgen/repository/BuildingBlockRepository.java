package com.corporate.docgen.repository;

import com.corporate.docgen.domain.buildingblock.BuildingBlock;
import com.corporate.docgen.domain.template.BlockType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface BuildingBlockRepository extends JpaRepository<BuildingBlock, Long> {
    List<BuildingBlock> findByType(BlockType type);
    List<BuildingBlock> findByCategory(String category);
    List<BuildingBlock> findByCreatedBy(String createdBy);
    List<BuildingBlock> findByNameContainingIgnoreCase(String name);
    List<BuildingBlock> findByTagsContaining(String tag);
}
