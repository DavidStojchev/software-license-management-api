package com.example.licensemanagment.service;

import com.example.licensemanagment.dto.ProductRequest;
import com.example.licensemanagment.dto.ProductResponse;
import com.example.licensemanagment.entity.Product;
import com.example.licensemanagment.exception.ResourceNotFoundException;
import com.example.licensemanagment.repository.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final AuditLogService auditLogService;

    public ProductService(ProductRepository productRepository,
                          AuditLogService auditLogService) {
        this.productRepository = productRepository;
        this.auditLogService = auditLogService;
    }

    public ProductResponse createProduct(ProductRequest request) {
        Product product = new Product(
                request.getName(),
                request.getVendorName(),
                request.getDescription()
        );

        Product savedProduct = productRepository.save(product);

        auditLogService.log(
                "Product",
                savedProduct.getId(),
                "CREATE_PRODUCT",
                "Created product: " + savedProduct.getName()
        );

        return mapToResponse(savedProduct);
    }

    public Page<ProductResponse> getAllProducts(Pageable pageable) {
        return productRepository.findByDeletedAtIsNull(pageable)
                .map(this::mapToResponse);
    }

    public ProductResponse getProductById(Long id) {
        Product product = productRepository.findById(id)
                .filter(p -> p.getDeletedAt() == null)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        return mapToResponse(product);
    }

    public void deleteProduct(Long id) {
        Product product = productRepository.findById(id)
                .filter(p -> p.getDeletedAt() == null)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        product.setDeletedAt(LocalDateTime.now());
        productRepository.save(product);

        auditLogService.log(
                "Product",
                product.getId(),
                "DELETE_PRODUCT",
                "Soft deleted product: " + product.getName()
        );
    }

    private ProductResponse mapToResponse(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getVendorName(),
                product.getDescription(),
                product.getCreatedAt(),
                product.getUpdatedAt()
        );
    }
}