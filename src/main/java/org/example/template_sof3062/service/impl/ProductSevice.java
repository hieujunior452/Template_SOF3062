package org.example.template_sof3062.service.impl;

import org.example.template_sof3062.entity.Product;

import java.util.List;

public interface ProductSevice {
    List<Product> findAll();
    Product findById(Long id);
    Product add(Product Product);
    Product update(Product Product, Long id);
    Product delete(Long id);
}
