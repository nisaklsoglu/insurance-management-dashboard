import { useEffect, useState } from "react";
import { useNavigate, useParams } from "react-router-dom";
import ProductForm from "../components/ProductForm";
import { getProductById, updateProduct } from "../api/productApi";
import BackButton from "../components/BackButton";

function ProductEditPage() {
    const { id } = useParams();
    const navigate = useNavigate();

    const [product, setProduct] = useState(null);
    const [loading, setLoading] = useState(true);

    useEffect(() => {
            let cancelled = false;
    
            async function fetchProduct() {
                try {
                    const data = await getProductById(id);
    
                    if(!cancelled){
                        setProduct(data);
                    }
                } catch (error) {
                    console.error(error);
    
                    if(!cancelled){
                        alert("Product could not be loaded.");
                    }
                } finally {
                    if(!cancelled){
                        setLoading(false);
                    }
                }
            }
    
            fetchProduct();
    
            return () => {
                cancelled = true;
            };
        }, [id]);

    const handleUpdate = async (updatedProduct) => {
        try {
            await updateProduct(id, updatedProduct);
            navigate(`/products/${id}`);
        } catch (error) {
            console.error(error);
            alert("Product could not be updated.");
        }
    };

    if(loading){
        return <div className="alert alert-secondary">...Loading</div>;
    }

    if(!product){
        return <div className="alert alert-danger">Product not found.</div>;
    }

    return (
        <div>
            <BackButton/>
            <h1 className="page-title">Edit Product</h1>

            <ProductForm
                initialValues={product}
                onSubmit={handleUpdate}
                buttonText={"Update Product"}
            />
        </div>
    );
}

export default ProductEditPage;