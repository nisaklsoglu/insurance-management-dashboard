package com.safehaven.insuranceadmin.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.safehaven.insuranceadmin.entity.Cover;

@Repository
public interface CoverRepository extends JpaRepository<Cover, Long>{
    List<Cover> findByInsuranceProductId(Long productId);
}
