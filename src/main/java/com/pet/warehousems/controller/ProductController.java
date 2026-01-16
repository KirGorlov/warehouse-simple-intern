package com.pet.warehousems.controller;

import com.pet.warehousems.dto.ProductRequest;
import com.pet.warehousems.dto.ProductResponse;
import com.pet.warehousems.entity.Product;
import com.pet.warehousems.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductResponse create(@RequestBody ProductRequest request) {
        Product product = productService.createProduct(
                request.getTitle(),
                request.getQuantity(),
                request.getPrice()
        );
        return toResponse(product);
    }

    @GetMapping("/{id}")
    public ProductResponse getById(@PathVariable Long id) {
        return toResponse(productService.getProduct(id));
    }

    @GetMapping
    public List<ProductResponse> getAll() {
        return productService.getAllProducts()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    private ProductResponse toResponse(Product product) {
        ProductResponse response = new ProductResponse();
        response.setId(product.getId());
        response.setTitle(product.getTitle());
        response.setQuantity(product.getQuantity());
        response.setPrice(product.getPrice());
        return response;
    }
}
