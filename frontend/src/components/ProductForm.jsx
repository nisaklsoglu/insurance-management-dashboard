import { useState } from "react";

const PRODUCT_TYPES = ["LIFE", "HOME", "TRAVEL", "AUTO"];

const initialState = {
    name: "",
    productionType: "TRAVEL",
    description: "",
    basePremium: "",
    active: true,
}; 

function ProductForm({ initialValues = initialState, onSubmit, buttonText}) {
    const[formData, setFormData] = useState({
        ...initialState,
        ...initialValues,
    });

    const handleChange = (e) => {
        const { name, value, type, checked } = e.target;

        setFormData({
            ...formData,
            [name]: type === "checkbox" ? checked : value,
        });
    };

    const handleSubmit = (e) => {
        e.preventDefault();

        const productPayload = {
            name: formData.name,
            productType: formData.productType || "TRAVEL",
            description: formData.description,
            basePremium: Number(formData.basePremium),
            active: formData.active,
        };
        onSubmit(productPayload);
    };

    return (
        <div className="card p-4">
            <form onSubmit={handleSubmit}>
                <div className="mb-3">
                    <label className="form-label">Product Name</label>
                    <input
                        type="text"
                        name="name"
                        className="form-control"
                        value={formData.name}
                        onChange={handleChange}
                        required
                    ></input>
                </div>

                <div className="mb-3">
                    <label className="form-label">Product Type</label>
                    <select
                        name="productType"
                        className="form-select"
                        value={formData.productionType}
                        onChange={handleChange}
                        required
                    >
                        {PRODUCT_TYPES.map((type) => (
                            <option key={type} value={type}>
                                {type}
                            </option>
                        ))}
                    </select>
                </div>

                <div className="mb-3">
                    <label className="form-label">Description</label>
                    <textarea
                        name="description"
                        className="form-control"
                        rows="4"
                        value={formData.description}
                        onChange={handleChange}
                    ></textarea>
                </div>

                <div className="mb-3">
                    <label className="form-label">Base Premium</label>
                    <input
                        type="number"
                        name="basePremium"
                        className="form-control"
                        value={formData.basePremium}
                        onChange={handleChange}
                        min="0"
                        required
                    ></input>
                </div>

                <div className="form-check mb-4">
                    <input
                        type="checkbox"
                        name="active"
                        className="form-check-input"
                        value={formData.active}
                        onChange={handleChange}
                        id="activeCheck"
                    ></input>
                    <label className="form-check-label" htmlFor="activeCheck">
                        Active
                    </label>
                </div>

                <button type="submit" className="btn btn-primary">
                    {buttonText}
                </button>
            </form>
        </div>
    );
}

export default ProductForm;