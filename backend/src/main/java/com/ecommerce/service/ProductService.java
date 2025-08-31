package com.ecommerce.service;

import com.ecommerce.dto.ProductDto;
import com.ecommerce.entity.Product;
import com.ecommerce.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public Page<ProductDto> getAllProducts(Pageable pageable) {
        Page<Product> products = productRepository.findByIsActiveTrue(pageable);
        return products.map(ProductDto::new);
    }

    public Page<ProductDto> getProductsByCategory(Product.Category category, Pageable pageable) {
        Page<Product> products = productRepository.findByCategoryAndIsActiveTrue(category, pageable);
        return products.map(ProductDto::new);
    }

    public Page<ProductDto> searchProducts(String searchTerm, Pageable pageable) {
        Page<Product> products = productRepository.searchProducts(searchTerm, pageable);
        return products.map(ProductDto::new);
    }

    public Page<ProductDto> getProductsByPriceRange(BigDecimal minPrice, BigDecimal maxPrice, Pageable pageable) {
        Page<Product> products = productRepository.findByPriceRange(minPrice, maxPrice, pageable);
        return products.map(ProductDto::new);
    }

    public Optional<ProductDto> getProductById(Long id) {
        return productRepository.findById(id)
                .filter(Product::isActive)
                .map(ProductDto::new);
    }

    public List<ProductDto> getAvailableProducts() {
        List<Product> products = productRepository.findByIsActiveTrueAndStockQuantityGreaterThan(0);
        return products.stream()
                .map(ProductDto::new)
                .collect(Collectors.toList());
    }

    public ProductDto createProduct(ProductDto productDto) {
        Product product = new Product();
        product.setName(productDto.getName());
        product.setDescription(productDto.getDescription());
        product.setPrice(productDto.getPrice());
        product.setStockQuantity(productDto.getStockQuantity());
        product.setImageUrl(productDto.getImageUrl());
        product.setCategory(productDto.getCategory());
        product.setActive(productDto.isActive());

        Product savedProduct = productRepository.save(product);
        return new ProductDto(savedProduct);
    }

    public Optional<ProductDto> updateProduct(Long id, ProductDto productDto) {
        return productRepository.findById(id)
                .map(product -> {
                    product.setName(productDto.getName());
                    product.setDescription(productDto.getDescription());
                    product.setPrice(productDto.getPrice());
                    product.setStockQuantity(productDto.getStockQuantity());
                    product.setImageUrl(productDto.getImageUrl());
                    product.setCategory(productDto.getCategory());
                    product.setActive(productDto.isActive());
                    
                    Product savedProduct = productRepository.save(product);
                    return new ProductDto(savedProduct);
                });
    }

    public boolean deleteProduct(Long id) {
        return productRepository.findById(id)
                .map(product -> {
                    product.setActive(false);
                    productRepository.save(product);
                    return true;
                })
                .orElse(false);
    }

    public boolean updateStock(Long productId, Integer quantity) {
        return productRepository.findById(productId)
                .map(product -> {
                    int newStock = product.getStockQuantity() - quantity;
                    if (newStock >= 0) {
                        product.setStockQuantity(newStock);
                        productRepository.save(product);
                        return true;
                    }
                    return false;
                })
                .orElse(false);
    }
}
