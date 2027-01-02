package com.mathias.pos.controller;

import com.mathias.pos.dto.CreateProductRequest;
import com.mathias.pos.dto.ProductResponse;
import com.mathias.pos.dto.UpdateProductRequest;
import com.mathias.pos.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public ResponseEntity<ProductResponse> create(@Valid @RequestBody CreateProductRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(productService.create(request));
    }

    @GetMapping
    public ResponseEntity<List<ProductResponse>> getAll() {
        return ResponseEntity.status(HttpStatus.OK).body(productService.findAll());
    }

    @GetMapping("/code/{code}")
    public ResponseEntity<ProductResponse> getByCode(@PathVariable String code) {
        return ResponseEntity.status(HttpStatus.OK).body(productService.findByCode(code));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductResponse> update(@PathVariable Long id, @Valid @RequestBody UpdateProductRequest request) {
        return ResponseEntity.status(HttpStatus.OK).body(productService.update(id, request));
    }

    @PatchMapping("/{id}/activate")
    public ResponseEntity<Void> activateById(@PathVariable Long id) {
        productService.activateById(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<Void> deactivateById(@PathVariable Long id) {
        productService.deactivateById(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

}
