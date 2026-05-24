import { useEffect, useState } from "react";
import { Link, useParams } from "react-router-dom";
import {
    getProductById,
    getCoversByProductId,
    createCover,
    updateCover,
    deleteCover,
} from "../api/productApi";
import CoverForm from "../components/CoverForm";
import CoverTable from "../components/CoverTable";
import BackButton from "../components/BackButton";

function ProductDetailPage() {
    const { id } = useParams();

    const [product, setProduct] = useState(null);
    const [covers, setCovers] = useState([]);
    const [editingCover, setEditingCover] = useState(null);
    const [loading, setLoading] = useState(true);
    const [formKey, setFormKey] = useState(0);

    const refreshCovers = async () => {
        try {
            const data = await getCoversByProductId(id);
            console.log("GET covers response:", data)

            setCovers(Array.isArray(data) ? data : []);
        } catch (error) {
            console.error("Covers refresh error:", error);
            alert("Covers could not be refreshed.");
        }
    };

    useEffect(() => {
        let cancelled = false;

        async function fetchPageData() {
            try {
                const [ productData, coversData ] = await Promise.all([
                    getProductById(id),
                    getCoversByProductId(id),
                ]);

                if(!cancelled){
                    setProduct(productData);
                    setCovers(coversData);
                }
            } catch (error) {
                console.error(error);

                if(!cancelled){
                    alert("Product details could not be loaded");
                }
            } finally {
                if(!cancelled){
                    setLoading(false);
                }
            }
        }

        fetchPageData();

        return () => {
            cancelled = true;
        };
    }, [id]);

    const handleCoverSubmit = async (cover) => {
        try {
            console.log("Submitting cover:", cover);
            console.log("Product id:", id);

            if(editingCover) {
                await updateCover(id, editingCover.id, cover);
                setEditingCover(null);
            } else {
                const savedCover = await createCover(id, cover);
                console.log("Saved cover:", savedCover);
                setFormKey((prev) => prev + 1)
            }

            await refreshCovers();
        } catch (error) {
            console.error(error);
            alert("Cover operation failed.");
        }
    };

    const handleCoverDelete = async (coverId) => {
        const confirmed = window.confirm(
            "Are you sure you want to delete this cover?"
        );

        if(!confirmed) return;

        try {
            await deleteCover(id, coverId);
            refreshCovers();
        } catch (error) {
            console.error(error);
            alert("Cover could not be deleted.");
        }
    };

    if(loading){
        return <div className="alert alert-secondary">Loading...</div>;
    }

    if(!product){
        return <div className="alert alert-danger">"Product not found.</div>;
    }

    console.log("Current covers state: ", covers);

    return (
        <div>
            <div className="d-flex justify-content-between align-items-center mb-3">
                <BackButton/>
                <h1 className="page-title">{product.name}</h1>

                <Link to={`/products/${id}/edit`} className="btn btn-outline-warning">
                    Edit Product
                </Link>
            </div>

            <div className="card p-4 mb-4">
                <div className="row">
                    <div className="col-md-6">
                        <p>
                            <strong>Product Type:</strong> 
                            {product.productType || product.type || "No type"}
                        </p>
                        <p>
                            <strong>Base Premium:</strong> {product.basePremium}
                        </p>
                        <p>
                            <strong>Status:</strong>{" "}
                            <span
                                className={`badge ${
                                    product.active ? "badge-active" : "badge-inactive"
                                }`}
                            >
                                {product.active ? "Active" : "Inactive"}
                            </span>
                        </p>
                    </div>

                    <div className="col-md-6">
                        <p>
                            <strong>Description:</strong>
                        </p>
                        <p>
                            {product.description || "No description provided."}
                        </p>
                    </div>
                </div>
            </div>

            <CoverForm
                key={editingCover ? editingCover.id : `new-cover-${formKey}`}
                initialValues={editingCover}
                onSubmit={handleCoverSubmit}
                onCancel={() => setEditingCover(null)}
            />

            <CoverTable
                covers={covers}
                onEdit={setEditingCover}
                onDelete={handleCoverDelete}
            />
        </div>
    );
}

export default ProductDetailPage;