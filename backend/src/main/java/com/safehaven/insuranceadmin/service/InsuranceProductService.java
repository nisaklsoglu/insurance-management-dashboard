package com.safehaven.insuranceadmin.service;

import java.util.List;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;


import com.safehaven.insuranceadmin.entity.InsuranceProduct;
import com.safehaven.insuranceadmin.entity.ProductType;
import com.safehaven.insuranceadmin.repository.InsuranceProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class InsuranceProductService {
    
    private final InsuranceProductRepository productRepository;

    // get all products
    public List<InsuranceProduct> getAllProducts(){
        return productRepository.findAll();
    }

    // get one products details
    public InsuranceProduct getProductById(Long id){
        return productRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
    }

    // create a new product
    public InsuranceProduct createProduct(InsuranceProduct product){
        return productRepository.save(product);
    }

    // update a product info
    public InsuranceProduct updateProduct(Long id, InsuranceProduct updatedProduct){
        InsuranceProduct product = getProductById(id);

        product.setName(updatedProduct.getName());
        product.setProductType(updatedProduct.getProductType());
        product.setDescription(updatedProduct.getDescription());
        product.setBasePremium(updatedProduct.getBasePremium());
        product.setActive(updatedProduct.getActive());

        return productRepository.save(product);
    }

    // delete a product
    public void deleteProduct(Long id){
        InsuranceProduct product = getProductById(id);
        productRepository.delete(product);
    }

    // update status
    public InsuranceProduct updateProductStatus(Long id, Boolean active){
        InsuranceProduct product = getProductById(id);
        product.setActive(active);
        return productRepository.save(product);
    }

    // filter products
    public List<InsuranceProduct> filterProducts(
        Boolean active, 
        ProductType type, 
        String name,
        Double minPremium,
        Double maxPremium
    ){
        Specification<InsuranceProduct> spec = (root, query, cb) -> cb.conjunction();

        if(active != null){
            spec = spec.and((root, query, cb) ->
                    cb.equal(root.get("active"), active)
            );
        }

        if(type != null){
            spec = spec.and((root, query, cb) ->
                    cb.equal(root.get("productType"), type)
            );
        }

        if(name != null && !name.isBlank()){
            spec = spec.and((root, query, cb) ->
                    cb.like(
                        cb.lower(root.get("name")),
                        "%" + name.toLowerCase() + "%"
                    )
            );
        }

        if(minPremium != null){
            spec = spec.and((root, query, cb) ->
                    cb.greaterThanOrEqualTo(root.get("basePremium"), minPremium)
            );
        }

        if(maxPremium != null){
            spec = spec.and((root, query, cb) ->
                    cb.lessThanOrEqualTo(root.get("basePremium"), maxPremium)
            );
        }

        return productRepository.findAll(spec);
    }
}
