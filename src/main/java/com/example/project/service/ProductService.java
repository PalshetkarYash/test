package com.example.project.service;

import com.example.project.dto.ProductDTO;
import com.example.project.dto.ProductDetailRequestDTO;
import com.example.project.dto.ProductRequestDTO;
import java.util.List;
import java.util.Optional;

public interface ProductService {
    List<ProductDTO> getAllProducts();
    Optional<ProductDTO> getProductById(Integer productId);
    ProductDTO createProduct(ProductRequestDTO request);
    ProductDTO updateProduct(Integer productId, ProductRequestDTO request);
    void deleteProduct(Integer productId);
    
    // New methods
    List<ProductDTO> getProductsByCategoryId(Integer categoryId);
    ProductDTO addDetailToProduct(Integer productId, ProductDetailRequestDTO detailRequest);
    ProductDTO updateDetailForProduct(Integer productId, Integer detailId, ProductDetailRequestDTO detailRequest);
    void removeDetailFromProduct(Integer productId, Integer detailId);
    
    List<ProductDTO.ProductDetailDTO> getProductDetails(Integer productId);
    List<ProductDTO> getProductsByCategoryName(String categoryName);

}

