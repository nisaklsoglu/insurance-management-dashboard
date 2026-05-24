package com.safeheaven.insuranceadmin.service;

import com.safehaven.insuranceadmin.entity.InsuranceProduct;
import com.safehaven.insuranceadmin.entity.ProductType;
import com.safehaven.insuranceadmin.repository.InsuranceProductRepository;
import com.safehaven.insuranceadmin.service.InsuranceProductService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class InsuranceProductServiceTest {

    @Mock
    private InsuranceProductRepository productRepository;

    @InjectMocks
    private InsuranceProductService productService;

    @Test
    void shouldCreateProduct() {
        InsuranceProduct product = new InsuranceProduct();
        product.setName("Travel Safe Plus");
        product.setProductType(ProductType.TRAVEL);
        product.setDescription("Travel insurance");
        product.setBasePremium(BigDecimal.valueOf(250));
        product.setActive(true);

        InsuranceProduct savedProduct = new InsuranceProduct();
        savedProduct.setId(1L);
        savedProduct.setName("Travel Safe Plus");
        savedProduct.setProductType(ProductType.TRAVEL);
        savedProduct.setDescription("Travel insurance");
        savedProduct.setBasePremium(BigDecimal.valueOf(250));
        savedProduct.setActive(true);

        when(productRepository.save(product)).thenReturn(savedProduct);

        InsuranceProduct result = productService.createProduct(product);

        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getName()).isEqualTo("Travel Safe Plus");
        assertThat(result.getProductType()).isEqualTo(ProductType.TRAVEL);
        assertThat(result.getActive()).isTrue();

        verify(productRepository, times(1)).save(product);
    }

    @Test
    void shouldFindProductById() {
        InsuranceProduct product = new InsuranceProduct();
        product.setId(1L);
        product.setName("Home Protect");
        product.setProductType(ProductType.HOME);
        product.setActive(true);

        when(productRepository.findById(1L)).thenReturn(Optional.of(product));

        InsuranceProduct result = productService.getProductById(1L);

        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getName()).isEqualTo("Home Protect");

        verify(productRepository, times(1)).findById(1L);
    }

    @Test
    void shouldDeleteProduct() {
        InsuranceProduct product = new InsuranceProduct();
        product.setId(1L);
        product.setName("Travel Safe Plus");

        when(productRepository.findById(1L)).thenReturn(Optional.of(product));

        productService.deleteProduct(1L);

        verify(productRepository, times(1)).findById(1L);
        verify(productRepository, times(1)).delete(product);
    }

    @Test
    void shouldUpdateProductStatus() {
        InsuranceProduct product = new InsuranceProduct();
        product.setId(1L);
        product.setName("Travel Safe Plus");
        product.setActive(true);

        when(productRepository.findById(1L)).thenReturn(Optional.of(product));
        when(productRepository.save(product)).thenReturn(product);

        InsuranceProduct result = productService.updateProductStatus(1L, false);

        assertThat(result.getActive()).isFalse();

        verify(productRepository).findById(1L);
        verify(productRepository).save(product);
    }
}