import { useEffect, useState } from "react";
import { Link } from "react-router-dom";
import ProductFilters from "../components/ProductFilters";
import ProductTable from "../components/ProductTable";
import {
    getProducts,
    deleteProduct,
    updateProductStatus,
} from "../api/productApi"

function ProductListPage() {
    const [products, setProducts] = useState([]);
    const [filters, setFilters] = useState({
        name: "",
        type: "",
        active: "",
        minPremium: "",
        maxPremium: "",
    });

    const [loading, setLoading] = useState(false);
    const [error, setError] = useState("");

    const loadProducts = async () => {
        try{
            const data = await getProducts(filters);
            console.log("Products response:", data);

            const productsArray = Array.isArray(data) ? data : data.content || [];
            setProducts(productsArray);
        }catch(error){
            console.error("Products load error:", error);
            setError("Products could not be refreshed");
        }
    };

    useEffect(() => {
        let cancelled = false;

        async function fetchProducts() {
            try {
                setLoading(true);
                setError("");

                const data = await getProducts(filters);
                console.log("Products response:", data);

                const productsArray = Array.isArray(data) ? data : data.content || [];

                if(!cancelled){
                    setProducts(productsArray);
                }
            } catch (error) {
                console.error("Products load error", error);

                if(!cancelled){
                    setError("Products could not be loaded.");
                }
            } finally {
                if(!cancelled){
                    setLoading(false);
                }
            }
        }

        fetchProducts();

        return () => {
            cancelled = true;
        };
    }, [filters]);

    const handleDelete = async (id) => {
        const confirmed = window.confirm(
            "Are you sure you want to delete this product?"
        );

        if(!confirmed) return;

        try {
            await deleteProduct(id);
            loadProducts();
        } catch (error) {
            console.error(error);
            alert("Prodcut could not be deleted!");
        }
    };

    const handleStatusChange = async (id, active) => {
        try {
            await updateProductStatus(id, active);
            loadProducts();
        } catch (error) {
            console.error(error);
            alert("Product status could not be updated");
        }
    };

    const resetFilters = () => {
        setFilters({
            name: "",
            type: "",
            active: "",
            minPremium: "",
            maxPremium: "",
        });
    };

    return (
        <div>
            <div className="d-flex justify-content-between align-items-center mb-3">
                <h1 className="page-title">Insurance Products</h1>

                <Link to="/products/new" className="btn btn-primary">
                    + New Product
                </Link>
            </div>

            <ProductFilters
                filters={filters}
                onChange={setFilters}
                onReset={resetFilters}
            />

            {loading && <div className="alert alert-secondary">Loading...</div>}

            {error && <div className="alert alert-danger">{error}</div>}

            {!loading && !error && (
                <ProductTable
                    products={products}
                    onDelete={handleDelete}
                    onStatusChange={handleStatusChange}
                />
            )}
        </div>
    );
}

export default ProductListPage;