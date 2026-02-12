package com.electronics.product.service;

import com.electronics.product.entity.Product;
import com.electronics.product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository repository;

    @Cacheable(value = "product", key = "'all'")
    public Page<Product> all(String search, Pageable pageable) {
        return search == null ? repository.findAll(pageable) : repository.findByNameContainingIgnoreCase(search, pageable);
    }

    @Cacheable(value = "product", key = "#id")
    public Product byId(Long id) { return repository.findById(id).orElseThrow(); }

    @CacheEvict(value = "product", allEntries = true)
    public Product save(Product product) { return repository.save(product); }

    @CacheEvict(value = "product", allEntries = true)
    public void delete(Long id) { repository.deleteById(id); }
}
