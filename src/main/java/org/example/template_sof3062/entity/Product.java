package org.example.template_sof3062.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Entity
@Data
@Table(name = "products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Size(min = 5, message = "Product name must be at least 5 characters long")
    private String name;

    private Double price;

    @ManyToOne
    private Category category;
}
