package com.corporate.docgen.data;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DummyProduct {
    private String id;
    private String name;
    private String casNumber;
    private String description;
    private String category;
    private String manufacturer;
    private String formula;
    private Double molecularWeight;
    private String physicalState;
    private Boolean hasHazards;
    private List<String> hazardStatements;
    private List<String> precautionaryStatements;
    private List<Map<String, String>> safetyInfo;
    private Map<String, Object> additionalProperties;
}
