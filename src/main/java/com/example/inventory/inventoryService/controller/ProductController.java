package com.example.inventory.inventoryService.controller;


import com.example.inventory.inventoryService.dto.ProductDto;
import com.example.inventory.inventoryService.entity.Product;
import com.example.inventory.inventoryService.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping
    public List<ProductDto> getAllProducts()
    {
       return productService.getAllProducts();
    }


}
