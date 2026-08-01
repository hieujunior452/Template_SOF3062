package org.example.template_sof3062.repository;

import org.example.template_sof3062.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Long> {
}
