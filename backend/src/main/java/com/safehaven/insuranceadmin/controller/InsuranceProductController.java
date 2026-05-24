package com.safehaven.insuranceadmin.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.safehaven.insuranceadmin.entity.InsuranceProduct;
import com.safehaven.insuranceadmin.entity.ProductType;
import com.safehaven.insuranceadmin.service.InsuranceProductService;

import lombok.RequiredArgsConstructor;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class InsuranceProductController {
    
    private final InsuranceProductService productService;

    // product details
    @GetMapping("/{id}")
    public InsuranceProduct getProductById(@PathVariable Long id){
        return productService.getProductById(id);
    }

    // create a new product
    @PostMapping()
    public InsuranceProduct createProduct(@RequestBody InsuranceProduct product){
        return productService.createProduct(product);
    }

    // update a product
    @PutMapping("/{id}")
    public InsuranceProduct updateProduct(@PathVariable Long id, @RequestBody InsuranceProduct product){
        return productService.updateProduct(id, product);
    }

    // delete product
    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id){
        productService.deleteProduct(id);
    }

    // change status
    @PatchMapping("/{id}/status")
    public InsuranceProduct updateStatus(@PathVariable Long id, @RequestParam Boolean active){
        return productService.updateProductStatus(id, active);
    }

    // filters
    @GetMapping
    public List<InsuranceProduct> getProducts(
        @RequestParam(required = false) Boolean active,
        @RequestParam(required = false) ProductType type,
        @RequestParam(required = false) String name,
        @RequestParam(required = false) Double minPremium,
        @RequestParam(required = false) Double maxPremium
    ){
        return productService.filterProducts(active, type, name, minPremium, maxPremium);
    }

}


