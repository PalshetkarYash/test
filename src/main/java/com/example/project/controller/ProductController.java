package com.example.project.controller;

import com.example.project.dto.ProductDTO;
import com.example.project.dto.ProductDetailRequestDTO;
import com.example.project.dto.ProductRequestDTO;
import com.example.project.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping
    public ResponseEntity<List<ProductDTO>> getAllProducts() {
        return ResponseEntity.ok(productService.getAllProducts());
    }

    @GetMapping("/{productId}")
    public ResponseEntity<ProductDTO> getProductById(@PathVariable("productId") Integer productId) {
        return productService.getProductById(productId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ProductDTO> createProduct(@RequestBody ProductRequestDTO request) {
        ProductDTO newProduct = productService.createProduct(request);
        return new ResponseEntity<>(newProduct, HttpStatus.CREATED);
    }

    // ✅ FIX: Added the explicit name to the @PathVariable
    @PutMapping("/{productId}")
    public ResponseEntity<ProductDTO> updateProduct(
            @PathVariable("productId") Integer productId, 
            @RequestBody ProductRequestDTO request) {
        return ResponseEntity.ok(productService.updateProduct(productId, request));
    }

    @DeleteMapping("/{productId}")
    public ResponseEntity<Void> deleteProduct(@PathVariable("productId") Integer productId) {
        productService.deleteProduct(productId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/category/{categoryId}")
    public ResponseEntity<List<ProductDTO>> getProductsByCategory(@PathVariable("categoryId") Integer categoryId) {
        return ResponseEntity.ok(productService.getProductsByCategoryId(categoryId));
    }

    @PostMapping("/{productId}/details")
    public ResponseEntity<ProductDTO> addProductDetail(
            @PathVariable("productId") Integer productId,
            @RequestBody ProductDetailRequestDTO detailRequest) {
        return ResponseEntity.ok(productService.addDetailToProduct(productId, detailRequest));
    }

    @PutMapping("/{productId}/details/{detailId}")
    public ResponseEntity<ProductDTO> updateProductDetail(
            @PathVariable("productId") Integer productId,
            @PathVariable("detailId") Integer detailId,
            @RequestBody ProductDetailRequestDTO detailRequest) {
        return ResponseEntity.ok(productService.updateDetailForProduct(productId, detailId, detailRequest));
    }

    @DeleteMapping("/{productId}/details/{detailId}")
    public ResponseEntity<Void> removeProductDetail(
            @PathVariable("productId") Integer productId,
            @PathVariable("detailId") Integer detailId) {
        productService.removeDetailFromProduct(productId, detailId);
        return ResponseEntity.noContent().build();
    }
    

    @GetMapping("/{productId}/details")
    public ResponseEntity<List<ProductDTO.ProductDetailDTO>> getProductDetails(@PathVariable("productId") Integer productId) {
    return ResponseEntity.ok(productService.getProductDetails(productId));
}
    
}