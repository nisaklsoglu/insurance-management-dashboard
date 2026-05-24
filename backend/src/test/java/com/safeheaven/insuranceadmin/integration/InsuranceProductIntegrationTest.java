package com.safeheaven.insuranceadmin.integration;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.safehaven.insuranceadmin.InsuranceAdminApplication;
import com.safehaven.insuranceadmin.entity.InsuranceProduct;
import com.safehaven.insuranceadmin.entity.ProductType;
import com.safehaven.insuranceadmin.repository.InsuranceProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(classes = InsuranceAdminApplication.class)
@AutoConfigureMockMvc
@ActiveProfiles("test")
class InsuranceProductIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private InsuranceProductRepository productRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void cleanDatabase() {
        productRepository.deleteAll();
    }

    @Test
    void shouldCreateAndGetProduct() throws Exception {
        InsuranceProduct product = new InsuranceProduct();
        product.setName("Travel Safe Plus");
        product.setProductType(ProductType.TRAVEL);
        product.setDescription("Travel insurance");
        product.setBasePremium(BigDecimal.valueOf(250));
        product.setActive(true);

        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(product)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Travel Safe Plus"))
                .andExpect(jsonPath("$.productType").value("TRAVEL"));

        assertThat(productRepository.findAll()).hasSize(1);
    }

    @Test
    void shouldGetAllProducts() throws Exception {
        InsuranceProduct product = new InsuranceProduct();
        product.setName("Home Protect");
        product.setProductType(ProductType.HOME);
        product.setDescription("Home insurance");
        product.setBasePremium(BigDecimal.valueOf(500));
        product.setActive(true);

        productRepository.save(product);

        mockMvc.perform(get("/api/products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Home Protect"))
                .andExpect(jsonPath("$[0].productType").value("HOME"));
    }

    @Test
    void shouldFilterProductsByType() throws Exception {
        InsuranceProduct travelProduct = new InsuranceProduct();
        travelProduct.setName("Travel Safe Plus");
        travelProduct.setProductType(ProductType.TRAVEL);
        travelProduct.setBasePremium(BigDecimal.valueOf(250));
        travelProduct.setActive(true);

        InsuranceProduct homeProduct = new InsuranceProduct();
        homeProduct.setName("Home Protect");
        homeProduct.setProductType(ProductType.HOME);
        homeProduct.setBasePremium(BigDecimal.valueOf(500));
        homeProduct.setActive(true);

        productRepository.save(travelProduct);
        productRepository.save(homeProduct);

        mockMvc.perform(get("/api/products")
                        .param("type", "TRAVEL"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].productType").value("TRAVEL"));
    }

    @Test
    void shouldUpdateProductStatus() throws Exception {
        InsuranceProduct product = new InsuranceProduct();
        product.setName("Auto Shield");
        product.setProductType(ProductType.AUTO);
        product.setBasePremium(BigDecimal.valueOf(750));
        product.setActive(true);

        InsuranceProduct savedProduct = productRepository.save(product);

        mockMvc.perform(patch("/api/products/" + savedProduct.getId() + "/status")
                        .param("active", "false"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.active").value(false));
    }

    @Test
    void shouldDeleteProduct() throws Exception {
        InsuranceProduct product = new InsuranceProduct();
        product.setName("Life Secure");
        product.setProductType(ProductType.LIFE);
        product.setBasePremium(BigDecimal.valueOf(1000));
        product.setActive(true);

        InsuranceProduct savedProduct = productRepository.save(product);

        mockMvc.perform(delete("/api/products/" + savedProduct.getId()))
                .andExpect(status().isOk());

        assertThat(productRepository.findById(savedProduct.getId())).isEmpty();
    }
}