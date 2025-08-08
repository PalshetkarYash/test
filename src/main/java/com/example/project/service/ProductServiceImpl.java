package com.example.project.service;

import com.example.project.dto.ProductDTO;
import com.example.project.dto.ProductDetailRequestDTO;
import com.example.project.dto.ProductRequestDTO;
import com.example.project.model.Category;
import com.example.project.model.Config;
import com.example.project.model.Product;
import com.example.project.model.ProductDetail;
import com.example.project.repository.CategoryRepository;
import com.example.project.repository.ConfigRepository;
import com.example.project.repository.ProductDetailRepository;
import com.example.project.repository.ProductRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired private ProductRepository productRepository;
    @Autowired private CategoryRepository categoryRepository;
    @Autowired private ProductDetailRepository productDetailRepository;
    @Autowired private ConfigRepository configRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ProductDTO> getAllProducts() {
        return productRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ProductDTO> getProductById(Integer productId) {
        return productRepository.findById(productId).map(this::convertToDTO);
    }

    @Override
    @Transactional
    public ProductDTO createProduct(ProductRequestDTO request) {
        Category category = categoryRepository.findById(request.ctgMasterId())
                .orElseThrow(() -> new EntityNotFoundException("Category not found: " + request.ctgMasterId()));
                
        Product product = new Product();
        product.setCategory(category);
        product.setProdName(request.prodName());
        product.setProdSdesc(request.prodSdesc());
        product.setProdBdesc(request.prodBdesc());
        product.setMrpPrice(request.mrpPrice());
        product.setLoyalPrice(request.loyalPrice());
        product.setLoyaltyPoints(request.loyaltyPoints());
        product.setProductImg(request.productImg());
        
        Product savedProduct = productRepository.save(product);
        return convertToDTO(savedProduct);
    }

    @Override
    @Transactional
    public ProductDTO updateProduct(Integer productId, ProductRequestDTO request) {
        Product existingProduct = productRepository.findById(productId)
                .orElseThrow(() -> new EntityNotFoundException("Product not found: " + productId));
                
        Category category = categoryRepository.findById(request.ctgMasterId())
                .orElseThrow(() -> new EntityNotFoundException("Category not found: " + request.ctgMasterId()));
                
        existingProduct.setCategory(category);
        existingProduct.setProdName(request.prodName());
        existingProduct.setProdSdesc(request.prodSdesc());
        existingProduct.setProdBdesc(request.prodBdesc());
        existingProduct.setMrpPrice(request.mrpPrice());
        existingProduct.setLoyalPrice(request.loyalPrice());
        existingProduct.setLoyaltyPoints(request.loyaltyPoints());
        existingProduct.setProductImg(request.productImg());

        Product updatedProduct = productRepository.save(existingProduct);
        return convertToDTO(updatedProduct);
    }

    @Override
    @Transactional
    public void deleteProduct(Integer productId) {
        if (!productRepository.existsById(productId)) {
            throw new EntityNotFoundException("Product not found: " + productId);
        }
        productRepository.deleteById(productId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductDTO> getProductsByCategoryId(Integer categoryId) {
        return productRepository.findByCategoryCtgMasterId(categoryId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<ProductDTO> getProductsByCategoryName(String categoryName) {
        return productRepository.findByCategory_CtgNameIgnoreCase(categoryName).stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductDTO.ProductDetailDTO> getProductDetails(Integer productId) {
        if (!productRepository.existsById(productId)) {
            throw new EntityNotFoundException("Product not found with id: " + productId);
        }
        
        List<ProductDetail> details = productDetailRepository.findByProductProductId(productId);
        
        return details.stream()
                .map(detail -> new ProductDTO.ProductDetailDTO(
                        detail.getConfig().getConfigName(),
                        detail.getConfigDtls()
                ))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public ProductDTO addDetailToProduct(Integer productId, ProductDetailRequestDTO detailRequest) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new EntityNotFoundException("Product not found: " + productId));
        Config config = configRepository.findById(detailRequest.configId())
                .orElseThrow(() -> new EntityNotFoundException("Config not found: " + detailRequest.configId()));
        
        ProductDetail newDetail = new ProductDetail();
        newDetail.setProduct(product);
        newDetail.setConfig(config);
        newDetail.setConfigDtls(detailRequest.configDtls());
        
        product.getDetails().add(newDetail);
        
        Product savedProduct = productRepository.save(product);
        return convertToDTO(savedProduct);
    }

    @Override
    @Transactional
    public ProductDTO updateDetailForProduct(Integer productId, Integer detailId, ProductDetailRequestDTO detailRequest) {
        ProductDetail existingDetail = productDetailRepository.findById(detailId)
                .orElseThrow(() -> new EntityNotFoundException("Product detail not found: " + detailId));
        
        if (!existingDetail.getProduct().getProductId().equals(productId)) {
            throw new SecurityException("Product detail does not belong to the specified product.");
        }
        
        existingDetail.setConfigDtls(detailRequest.configDtls());
        productDetailRepository.save(existingDetail);

        return getProductById(productId).orElseThrow();
    }

    @Override
    @Transactional
    public void removeDetailFromProduct(Integer productId, Integer detailId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new EntityNotFoundException("Product not found: " + productId));
                
        product.getDetails().removeIf(detail -> detail.getProdDtlId().equals(detailId));
        
        productRepository.save(product);
    }

    private ProductDTO convertToDTO(Product product) {
        List<ProductDTO.ProductDetailDTO> detailDTOs = product.getDetails().stream()
                .map(detail -> new ProductDTO.ProductDetailDTO(
                        detail.getConfig().getConfigName(),
                        detail.getConfigDtls()
                ))
                .collect(Collectors.toList());

        return new ProductDTO(
                product.getProductId(),
                product.getProdName(),
                product.getProdSdesc(),
                product.getProdBdesc(),
                product.getMrpPrice(),
                product.getLoyalPrice(),
                product.getLoyaltyPoints(),
                product.getProductImg(),
                product.getCategory().getCtgName(),
                detailDTOs
        );
    }
}