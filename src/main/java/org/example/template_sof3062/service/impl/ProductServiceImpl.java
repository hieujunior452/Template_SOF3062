package org.example.template_sof3062.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.template_sof3062.entity.Product;
import org.example.template_sof3062.exception.CustomResourceNotFoundException;
import org.example.template_sof3062.repository.ProductRepository;
import org.example.template_sof3062.service.ProductSevice;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductSevice {

    private final ProductRepository productRepository;

    @Override
    public List<Product> findAll() {
        return productRepository.findAll();
    }

    @Override
    public Product findById(Long id) {
        return productRepository.findById(id).orElseThrow(() -> new CustomResourceNotFoundException("Product not found id: " + id));
    }

    @Override
    public Product add(Product product) {
        return productRepository.save(product);
    }

    @Override
    public Product update(Product product, Long id) {
        Product existing = findById(id);
        if (product.getName() != null){
            existing.setName(product.getName());
        }
        if (product.getPrice() != null){
            existing.setPrice(product.getPrice());
        }
        if (product.getCategory() != null){
            existing.setCategory(product.getCategory());
        }
        return productRepository.save(existing);
    }

    @Override
    public Product delete(Long id) {
        Product product = findById(id);
        if (product.getCategory() != null) {
            product.getCategory().getProducts().remove(product);
        }
        productRepository.delete(product);
        return product;
    }
}
