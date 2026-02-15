package com.example.inventory.inventoryService.controller;


import com.example.inventory.inventoryService.clients.OrdersFeignClient;
import com.example.inventory.inventoryService.dto.ProductDto;
import com.example.inventory.inventoryService.entity.Product;
import com.example.inventory.inventoryService.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

import java.util.List;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;
//    private final DiscoveryClient discoveryClient;
//    private final RestClient restClient;
    private final OrdersFeignClient ordersFeignClient;

    @GetMapping("helloOrders")
    public String helloOrder()
    {
//        ServiceInstance orderService = discoveryClient.getInstances("order-service").getFirst();
//
//       return restClient.get().uri(orderService.getUri()+"/core/helloOrders").retrieve().body(String.class);

        return ordersFeignClient.helloOrders();

    }


    @GetMapping
    public List<ProductDto> getAllProducts()
    {
       return productService.getAllProducts();
    }


}
