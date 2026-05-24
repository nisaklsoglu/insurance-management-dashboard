package com.safehaven.insuranceadmin.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.safehaven.insuranceadmin.entity.Cover;
import com.safehaven.insuranceadmin.entity.InsuranceProduct;
import com.safehaven.insuranceadmin.repository.CoverRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CoverService {
    
    private final CoverRepository coverRepository;
    private final InsuranceProductService productService;

    // get all covers for a product
    public List<Cover> getCoversByProduct(Long productId){
        return coverRepository.findByInsuranceProductId(productId);
    }

    // create new cover for a product
    public Cover addCoverToProduct(Long productId, Cover cover){
        InsuranceProduct product = productService.getProductById(productId);
        cover.setInsuranceProduct(product);
        return coverRepository.save(cover);
    }

    // update a cover
    public Cover updateCover(Long productId, Long coverId, Cover updatedCover){
        Cover cover = coverRepository.findById(coverId)
            .orElseThrow(() -> new RuntimeException("Cover not found with id: " + coverId));

        if(!cover.getInsuranceProduct().getId().equals(productId)){
            throw new RuntimeException("Cover does not belong to product id: " + productId);
        }

        cover.setCoverType(updatedCover.getCoverType());
        cover.setCoverageLimit(updatedCover.getCoverageLimit());
        cover.setDescription(updatedCover.getDescription());
        cover.setName(updatedCover.getName());

        return coverRepository.save(cover);
    }

    // delete a cover
    public void deleteCover(Long productId, Long coverId){
        Cover cover = coverRepository.findById(coverId)
            .orElseThrow(() -> new RuntimeException("Cover not found with id: " + coverId));

        if(!cover.getInsuranceProduct().getId().equals(productId)){
            throw new RuntimeException("Cover does not belong to product id: " + productId);
        }

        coverRepository.delete(cover);
    }
}
