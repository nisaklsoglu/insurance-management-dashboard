package com.safehaven.insuranceadmin.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.safehaven.insuranceadmin.entity.Cover;
import com.safehaven.insuranceadmin.service.CoverService;

import lombok.RequiredArgsConstructor;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/products/{productId}/covers")
@RequiredArgsConstructor
public class CoverController {
    
    private final CoverService coverService;

    // get covers by product
    @GetMapping()
    public List<Cover> getCoversByProduct(@PathVariable Long productId){
        return coverService.getCoversByProduct(productId);
    }

    // add cover for a product
    @PostMapping()
    public Cover addCoverToProduct(@PathVariable Long productId, @RequestBody Cover cover){
        return coverService.addCoverToProduct(productId, cover);
    }

    // update a cover
    @PutMapping("/{coverId}")
    public Cover updateCover(@PathVariable Long productId, 
                             @PathVariable Long coverId, 
                             @RequestBody Cover cover
    ){
        return coverService.updateCover(productId, coverId, cover);
    }

    // delete a cover
    @DeleteMapping("/{coverId}")
    public void deleteCover(@PathVariable Long productId, @PathVariable Long coverId){
        coverService.deleteCover(productId, coverId);
    }
}
