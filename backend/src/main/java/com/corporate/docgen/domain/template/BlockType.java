package com.corporate.docgen.domain.template;

public enum BlockType {
    // Static content blocks
    TEXT,
    HEADING,
    IMAGE,
    LOGO,
    DIVIDER,
    SPACER,
    
    // Data-bound blocks
    DATA_FIELD,      // Single field from PIM (e.g., product name)
    DATA_TABLE,      // Table with PIM data
    DATA_LIST,       // List of items
    
    // Layout blocks
    SECTION,
    TWO_COLUMN,
    THREE_COLUMN,
    
    // Dynamic blocks
    CONDITIONAL,     // Show/hide based on data
    REPEATER,        // Repeat based on data array
    
    // Special blocks
    PAGE_BREAK,
    HEADER,
    FOOTER,
    TABLE_OF_CONTENTS,
    SIGNATURE_FIELD
}
