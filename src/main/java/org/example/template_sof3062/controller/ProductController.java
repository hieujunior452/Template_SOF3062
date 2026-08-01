package org.example.template_sof3062.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.template_sof3062.entity.Product;
import org.example.template_sof3062.service.impl.ProductSevice;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductSevice productSevice;

    @GetMapping
    public ResponseEntity<List<Product>> getAll(){
        return ResponseEntity.ok(productSevice.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getById(@PathVariable Long id){
        return ResponseEntity.ok(productSevice.findById(id));
    }

    @PostMapping
    public ResponseEntity<Product> save(@Valid @RequestBody Product product){
        Product addproduct = productSevice.add(product);
        return ResponseEntity.created(null).body(addproduct);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Product> update(@Valid @RequestBody Product product, @PathVariable Long id){
        Product updateproduct = productSevice.update(product, id);
        return ResponseEntity.ok(updateproduct);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Product> delete(@PathVariable Long id){
        return ResponseEntity.ok(productSevice.delete(id));
    }
}
