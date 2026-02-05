package com.corporate.docgen.controller;

import com.corporate.docgen.data.DummyProduct;
import com.corporate.docgen.service.DummyProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ProductController {
    
    private final DummyProductService productService;
    
    @GetMapping
    public ResponseEntity<List<DummyProduct>> getAllProducts() {
        return ResponseEntity.ok(productService.getAllProducts());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<DummyProduct> getProduct(@PathVariable String id) {
        DummyProduct product = productService.getProductById(id);
        if (product != null) {
            return ResponseEntity.ok(product);
        }
        return ResponseEntity.notFound().build();
    }
    
    @PostMapping("/batch")
    public ResponseEntity<List<DummyProduct>> getProductsByIds(@RequestBody List<String> ids) {
        return ResponseEntity.ok(productService.getProductsByIds(ids));
    }
}
