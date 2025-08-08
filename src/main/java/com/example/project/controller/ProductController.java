package com.example.project.controller;

import com.example.project.dto.ProductDTO;
import com.example.project.dto.ProductDetailRequestDTO;
import com.example.project.dto.ProductRequestDTO;
import com.example.project.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    // IMPROVEMENT: Added pagination and sorting support.
    // Example URL: /api/products/all?page=0&size=10&sort=price,asc
    @GetMapping("/all")
    public ResponseEntity<Page<ProductDTO>> getAllProducts(Pageable pageable) {
        return ResponseEntity.ok(productService.getAllProducts(pageable));
    }

    @GetMapping("/{productId}")
    public ResponseEntity<ProductDTO> getProductById(@PathVariable("productId") Integer productId) {
        // The service now throws ResourceNotFoundException, which is handled by GlobalExceptionHandler.
        return ResponseEntity.ok(productService.getProductById(productId));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ProductDTO> createProduct(@Valid @RequestBody ProductRequestDTO request) {
        ProductDTO newProduct = productService.createProduct(request);
        return new ResponseEntity<>(newProduct, HttpStatus.CREATED);
    }

    @PutMapping("/{productId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ProductDTO> updateProduct(
            @PathVariable("productId") Integer productId, 
            @Valid @RequestBody ProductRequestDTO request) {
        return ResponseEntity.ok(productService.updateProduct(productId, request));
    }

    @DeleteMapping("/{productId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteProduct(@PathVariable("productId") Integer productId) {
        productService.deleteProduct(productId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/category/{categoryId}")
    public ResponseEntity<Page<ProductDTO>> getProductsByCategory(
            @PathVariable("categoryId") Integer categoryId, Pageable pageable) {
        return ResponseEntity.ok(productService.getProductsByCategoryId(categoryId, pageable));
    }

    @PostMapping("/{productId}/details")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ProductDTO> addProductDetail(
            @PathVariable("productId") Integer productId,
            @Valid @RequestBody ProductDetailRequestDTO detailRequest) {
        return ResponseEntity.ok(productService.addDetailToProduct(productId, detailRequest));
    }

    @PutMapping("/{productId}/details/{detailId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ProductDTO> updateProductDetail(
            @PathVariable("productId") Integer productId,
            @PathVariable("detailId") Integer detailId,
            @Valid @RequestBody ProductDetailRequestDTO detailRequest) {
        return ResponseEntity.ok(productService.updateDetailForProduct(productId, detailId, detailRequest));
    }
    
    // IMPROVEMENT: Enhanced search to filter by name and/or category.
    // Example URL: /api/products/search?name=iPhone&category=Mobiles
    @GetMapping("/search")
    public ResponseEntity<Page<ProductDTO>> searchProducts(
            @RequestParam(value = "name", required = false) String name,
            @RequestParam(value = "category", required = false) String categoryName,
            Pageable pageable) {
        return ResponseEntity.ok(productService.searchProducts(name, categoryName, pageable));
    }

    @DeleteMapping("/{productId}/details/{detailId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> removeProductDetail(
            @PathVariable("productId") Integer productId,
            @PathVariable("detailId") Integer detailId) {
        productService.removeDetailFromProduct(productId, detailId);
        return ResponseEntity.noContent().build();
    }
}