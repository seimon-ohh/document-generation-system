package com.corporate.docgen.service;

import com.corporate.docgen.data.DummyProduct;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class DummyProductService {
    
    private final List<DummyProduct> products;
    
    public DummyProductService() {
        this.products = initializeDummyProducts();
    }
    
    public List<DummyProduct> getAllProducts() {
        return new ArrayList<>(products);
    }
    
    public DummyProduct getProductById(String id) {
        return products.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
    
    public List<DummyProduct> getProductsByIds(List<String> ids) {
        return products.stream()
                .filter(p -> ids.contains(p.getId()))
                .toList();
    }
    
    private List<DummyProduct> initializeDummyProducts() {
        List<DummyProduct> list = new ArrayList<>();
        
        list.add(DummyProduct.builder()
                .id("PROD-001")
                .name("Sodium Chloride")
                .casNumber("7647-14-5")
                .description("Sodium chloride, commonly known as salt, is an ionic compound with the chemical formula NaCl. It is composed of equal numbers of positively charged sodium ions and negatively charged chloride ions.")
                .category("Inorganic Salt")
                .manufacturer("Chemical Supplies Inc.")
                .formula("NaCl")
                .molecularWeight(58.44)
                .physicalState("Crystalline Solid")
                .hasHazards(false)
                .hazardStatements(List.of())
                .precautionaryStatements(List.of("Store in a dry place", "Keep container tightly closed"))
                .safetyInfo(List.of(
                        Map.of("property", "Flash Point", "value", "Not applicable", "notes", "Non-flammable"),
                        Map.of("property", "Melting Point", "value", "801°C", "notes", ""),
                        Map.of("property", "Solubility", "value", "360 g/L (20°C)", "notes", "Highly soluble in water")
                ))
                .additionalProperties(Map.of(
                        "storageTemp", "Room temperature",
                        "shelfLife", "Indefinite",
                        "purity", "99.5%"
                ))
                .build());
        
        list.add(DummyProduct.builder()
                .id("PROD-002")
                .name("Acetone")
                .casNumber("67-64-1")
                .description("Acetone is a colorless, volatile, flammable liquid organic compound. It is the simplest and smallest ketone. It is miscible with water and serves as an important organic solvent.")
                .category("Organic Solvent")
                .manufacturer("Solvent Solutions Ltd.")
                .formula("C3H6O")
                .molecularWeight(58.08)
                .physicalState("Liquid")
                .hasHazards(true)
                .hazardStatements(List.of(
                        "H225: Highly flammable liquid and vapor",
                        "H319: Causes serious eye irritation",
                        "H336: May cause drowsiness or dizziness"
                ))
                .precautionaryStatements(List.of(
                        "P210: Keep away from heat, hot surfaces, sparks, open flames",
                        "P233: Keep container tightly closed",
                        "P305+P351+P338: IF IN EYES: Rinse cautiously with water",
                        "P403+P235: Store in a well-ventilated place. Keep cool"
                ))
                .safetyInfo(List.of(
                        Map.of("property", "Flash Point", "value", "-20°C", "notes", "Extremely flammable"),
                        Map.of("property", "Boiling Point", "value", "56°C", "notes", ""),
                        Map.of("property", "Vapor Pressure", "value", "24 kPa (20°C)", "notes", "High volatility")
                ))
                .additionalProperties(Map.of(
                        "storageTemp", "Cool, well-ventilated area",
                        "shelfLife", "2 years",
                        "purity", "99.9%"
                ))
                .build());
        
        list.add(DummyProduct.builder()
                .id("PROD-003")
                .name("Sulfuric Acid")
                .casNumber("7664-93-9")
                .description("Sulfuric acid is a highly corrosive strong mineral acid with the molecular formula H2SO4. It is a colorless to slightly yellow viscous liquid which is soluble in water.")
                .category("Inorganic Acid")
                .manufacturer("Industrial Acids Corp.")
                .formula("H2SO4")
                .molecularWeight(98.08)
                .physicalState("Liquid")
                .hasHazards(true)
                .hazardStatements(List.of(
                        "H314: Causes severe skin burns and eye damage",
                        "H335: May cause respiratory irritation"
                ))
                .precautionaryStatements(List.of(
                        "P260: Do not breathe dust/fume/gas/mist/vapors/spray",
                        "P280: Wear protective gloves/protective clothing/eye protection/face protection",
                        "P301+P330+P331: IF SWALLOWED: Rinse mouth. Do NOT induce vomiting",
                        "P305+P351+P338: IF IN EYES: Rinse cautiously with water for several minutes"
                ))
                .safetyInfo(List.of(
                        Map.of("property", "pH", "value", "<1", "notes", "Highly acidic"),
                        Map.of("property", "Boiling Point", "value", "337°C", "notes", "Decomposes"),
                        Map.of("property", "Specific Gravity", "value", "1.84", "notes", "Concentrated solution")
                ))
                .additionalProperties(Map.of(
                        "storageTemp", "Room temperature",
                        "shelfLife", "Indefinite if properly stored",
                        "concentration", "98%"
                ))
                .build());
        
        list.add(DummyProduct.builder()
                .id("PROD-004")
                .name("Ethanol")
                .casNumber("64-17-5")
                .description("Ethanol is a primary alcohol with the formula C2H6O. It is a volatile, flammable, colorless liquid with a characteristic wine-like odor and pungent taste.")
                .category("Alcohol")
                .manufacturer("Bio-Ethanol Industries")
                .formula("C2H5OH")
                .molecularWeight(46.07)
                .physicalState("Liquid")
                .hasHazards(true)
                .hazardStatements(List.of(
                        "H225: Highly flammable liquid and vapor",
                        "H319: Causes serious eye irritation"
                ))
                .precautionaryStatements(List.of(
                        "P210: Keep away from heat, hot surfaces, sparks, open flames",
                        "P233: Keep container tightly closed",
                        "P240: Ground and bond container and receiving equipment",
                        "P305+P351+P338: IF IN EYES: Rinse cautiously with water"
                ))
                .safetyInfo(List.of(
                        Map.of("property", "Flash Point", "value", "13°C", "notes", "Highly flammable"),
                        Map.of("property", "Boiling Point", "value", "78°C", "notes", ""),
                        Map.of("property", "Vapor Pressure", "value", "5.8 kPa (20°C)", "notes", "Volatile")
                ))
                .additionalProperties(Map.of(
                        "storageTemp", "Cool, well-ventilated area",
                        "shelfLife", "3 years",
                        "purity", "96%"
                ))
                .build());
        
        list.add(DummyProduct.builder()
                .id("PROD-005")
                .name("Calcium Carbonate")
                .casNumber("471-34-1")
                .description("Calcium carbonate is a chemical compound with the formula CaCO3. It is a common substance found in rocks and is the main component of shells of marine organisms and snails.")
                .category("Inorganic Compound")
                .manufacturer("Minerals & More Ltd.")
                .formula("CaCO3")
                .molecularWeight(100.09)
                .physicalState("Powder")
                .hasHazards(false)
                .hazardStatements(List.of())
                .precautionaryStatements(List.of(
                        "Store in a dry place",
                        "Avoid dust formation"
                ))
                .safetyInfo(List.of(
                        Map.of("property", "Melting Point", "value", "825°C (decomposes)", "notes", ""),
                        Map.of("property", "Solubility", "value", "0.013 g/L (25°C)", "notes", "Slightly soluble in water"),
                        Map.of("property", "pH", "value", "8-10", "notes", "Alkaline in water suspension")
                ))
                .additionalProperties(Map.of(
                        "storageTemp", "Room temperature",
                        "shelfLife", "Indefinite",
                        "grade", "Food grade"
                ))
                .build());
        
        return list;
    }
}
