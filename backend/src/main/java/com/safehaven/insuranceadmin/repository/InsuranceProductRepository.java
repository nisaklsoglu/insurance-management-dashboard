package com.safehaven.insuranceadmin.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import com.safehaven.insuranceadmin.entity.InsuranceProduct;

@Repository
public interface InsuranceProductRepository 
        extends JpaRepository<InsuranceProduct, Long>,
                JpaSpecificationExecutor<InsuranceProduct>{
    
    // // find by active
    // List<InsuranceProduct> findByActive(Boolean active);

    // // find by type
    // List<InsuranceProduct> findByProductType(ProductType productType);

    // // find by name
    // List<InsuranceProduct> findByNameContainingIgnoreCase(String name);
}
