import axios from "axios";

const API_BASE_URL = "http://localhost:8080/api";

const api = axios.create({
    baseURL: API_BASE_URL,
    headers: {
        "Content-Type": "application/json",
    },
});

// Prdocut APIs
export const getProducts = async (filters = {}) => {
    const params = {
        name: filters.name || undefined,
        type: filters.type || undefined,
        active: 
            filters.active === "" || filters.active === undefined ? undefined : filters.active,
        minPremium: filters.minPremium || undefined,
        maxPremium: filters.maxPremium || undefined,
    };

    console.log("Request params:", params);

    const response = await api.get("/products", { params });

    return response.data;
};

export const getProductById = async (id) => {
    const response = await api.get(`/products/${id}`);
    return response.data;
};

export const createProduct = async (product) => {
    const response = await api.post("/products", product);
    return response.data;
};

export const updateProduct = async (id, product) => {
    const response = await api.put(`/products/${id}`, product)
    return response.data;
};

export const deleteProduct = async (id) => {
    await api.delete(`/products/${id}`);
};

export const updateProductStatus = async (id, active) => {
    const response = await api.patch(`/products/${id}/status`, null, {
        params: { active },
    });

    return response.data;
}

// Cover APIs
export const getCoversByProductId = async (productId) => {
    const response = await api.get(`products/${productId}/covers`);
    return response.data;
};

export const createCover = async (productId, cover) => {
    const response = await api.post(`products/${productId}/covers`, cover);
    return response.data;
};

export const updateCover = async (productId, coverId, cover) => {
    const response = await api.put(`products/${productId}/covers/${coverId}`, cover);
    return response.data;
};

export const deleteCover = async (productId, coverId) => {
    await api.delete(`products/${productId}/covers/${coverId}`);
};