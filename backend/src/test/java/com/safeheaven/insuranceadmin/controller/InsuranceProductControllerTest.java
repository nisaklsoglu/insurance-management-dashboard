package com.safeheaven.insuranceadmin.controller;

import com.safehaven.insuranceadmin.InsuranceAdminApplication;
import org.springframework.test.context.ContextConfiguration;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.safehaven.insuranceadmin.controller.InsuranceProductController;
import com.safehaven.insuranceadmin.entity.InsuranceProduct;
import com.safehaven.insuranceadmin.entity.ProductType;
import com.safehaven.insuranceadmin.service.InsuranceProductService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.doNothing;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(InsuranceProductController.class)
@ContextConfiguration(classes = InsuranceAdminApplication.class)
class InsuranceProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private InsuranceProductService productService;

    @Test
    void shouldGetAllProducts() throws Exception {
        InsuranceProduct product = new InsuranceProduct();
        product.setId(1L);
        product.setName("Travel Safe Plus");
        product.setProductType(ProductType.TRAVEL);
        product.setBasePremium(BigDecimal.valueOf(250));
        product.setActive(true);

        when(productService.filterProducts(null, null, null, null, null))
        .thenReturn(List.of(product));

        mockMvc.perform(get("/api/products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Travel Safe Plus"))
                .andExpect(jsonPath("$[0].productType").value("TRAVEL"))
                .andExpect(jsonPath("$[0].active").value(true));
    }

    @Test
    void shouldGetProductById() throws Exception {
        InsuranceProduct product = new InsuranceProduct();
        product.setId(1L);
        product.setName("Home Protect");
        product.setProductType(ProductType.HOME);
        product.setActive(true);

        when(productService.getProductById(1L)).thenReturn(product);

        mockMvc.perform(get("/api/products/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Home Protect"));
    }

    @Test
    void shouldCreateProduct() throws Exception {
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

        when(productService.createProduct(any(InsuranceProduct.class)))
                .thenReturn(savedProduct);

        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(product)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Travel Safe Plus"));
    }

    @Test
    void shouldUpdateProductStatus() throws Exception {
        InsuranceProduct product = new InsuranceProduct();
        product.setId(1L);
        product.setName("Travel Safe Plus");
        product.setActive(false);

        when(productService.updateProductStatus(1L, false))
                .thenReturn(product);

        mockMvc.perform(patch("/api/products/1/status")
                        .param("active", "false"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.active").value(false));
    }

    @Test
    void shouldDeleteProduct() throws Exception {
        doNothing().when(productService).deleteProduct(1L);

        mockMvc.perform(delete("/api/products/1"))
                .andExpect(status().isOk());
    }
}