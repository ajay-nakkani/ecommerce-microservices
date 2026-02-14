package com.example.inventory.inventoryService.service;


import com.example.inventory.inventoryService.dto.ProductDto;
import com.example.inventory.inventoryService.entity.Product;
import com.example.inventory.inventoryService.repo.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final ModelMapper modelMapper;

    public List<ProductDto> getAllProducts() {

        List<Product> products = productRepository.findAll();
        return products.stream()
                       .map((element) -> modelMapper.map(element, ProductDto.class)).toList();

    }

    public ProductDto getProductById(Long id)
    {
        return productRepository.findById(id)
                                .map((element) -> modelMapper.map(element, ProductDto.class))
                                .orElseThrow(()->new RuntimeException("eroor"));
    }
}
