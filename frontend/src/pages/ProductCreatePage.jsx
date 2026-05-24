import { useNavigate } from "react-router-dom";
import ProductForm from "../components/ProductForm";
import { createProduct } from "../api/productApi";
import BackButton from "../components/BackButton";

function ProductCreatePage() {
    const navigate = useNavigate();

    const handleCreate = async (product) => {
        try {
            const createdProduct = await createProduct(product);
            navigate(`/products/${createdProduct.id}`);
        } catch (error) {
            console.error(error);
            alert("Product could not be created.");
        }
    };

    return (
        <div>
            <BackButton/>
            <h1 className="page-title">Create Product</h1>

            <ProductForm onSubmit={handleCreate} buttonText={"Create Product"} />
        </div>
    );
}

export default ProductCreatePage;