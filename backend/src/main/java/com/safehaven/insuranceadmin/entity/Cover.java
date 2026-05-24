package com.safehaven.insuranceadmin.entity;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Cover {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Long id;

   private String name;

   @Enumerated(EnumType.STRING)
   private CoverType coverType;

   private BigDecimal coverageLimit;

   private String description;

   @JsonIgnore
   @ManyToOne(fetch = FetchType.LAZY)
   @JoinColumn(name = "insurance_product_id")
   private InsuranceProduct insuranceProduct;

   // getters and setters
   public Long getId() {
    return id;
   }

   public void setId(Long id) {
    this.id = id;
   }

   public String getName() {
    return name;
   }

   public void setName(String name) {
    this.name = name;
   }

   public CoverType getCoverType() {
    return coverType;
   }

   public void setCoverType(CoverType coverType) {
    this.coverType = coverType;
   }

   public BigDecimal getCoverageLimit() {
    return coverageLimit;
   }

   public void setCoverageLimit(BigDecimal coverageLimit) {
    this.coverageLimit = coverageLimit;
   }

   public String getDescription() {
    return description;
   }

   public void setDescription(String description) {
    this.description = description;
   }

   public InsuranceProduct getInsuranceProduct() {
    return insuranceProduct;
   }

   public void setInsuranceProduct(InsuranceProduct insuranceProduct) {
    this.insuranceProduct = insuranceProduct;
   }
}
