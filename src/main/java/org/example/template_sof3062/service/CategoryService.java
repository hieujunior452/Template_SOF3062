package org.example.template_sof3062.service;

import org.example.template_sof3062.entity.Category;

import java.util.List;

public interface CategoryService {
    List<Category> findAll();
    Category findById(Long id);
    Category add(Category Category);
    Category update(Category Category, Long id);
    Category delete(Long id);
}
