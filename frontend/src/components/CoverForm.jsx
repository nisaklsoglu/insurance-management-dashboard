import { useState } from "react";

const COVER_TYPES = [
    "MEDICAL",
    "BAGGAGE",
    "LIABILITY",
    "PROPERTY_DAMAGE",
    "THEFT",
    "NATURAL_DISASTER",
    "TRIP_CANCELLATION",
];

const initialState = {
    name: "",
    coverType: "MEDICAL",
    coverageLimit: "",
    description: "",
};

function CoverForm({ initialValues, onSubmit, onCancel }) {
    const [formData, setFormData] = useState({
        ...initialState,
        ...initialValues,
    });

    const handleChange = (e) => {
        const { name, value}  = e.target;

        setFormData({
            ...formData,
            [name]: value,
        });
    };

    const handleSubmit = (e) => {
        e.preventDefault();

        const coverPayload = {
            ...formData,
            coverageLimit: Number(formData.coverageLimit),
        };

        onSubmit(coverPayload);

        if(!initialValues){
            setFormData(initialState);
        }
    };

    return (
        <div className="card p-4 mb-4">
            <h5 className="mb-3">
                {initialValues ? "Edit Cover" : "Add New Cover"}
            </h5>

            <form onSubmit={handleSubmit}>
                <div className="row g-3">
                    <div className="col-md-6">
                        <label className="form-label">Cover Name</label>
                        <input
                            type="text"
                            name="name"
                            className="form-control"
                            value={formData.name}
                            onChange={handleChange}
                            required
                        />
                    </div>

                    <div className="col-md-6">
                        <label className="form-label">Cover Type</label>
                        <select
                            name="coverType"
                            className="form-select"
                            value={formData.coverType}
                            onChange={handleChange}
                            required
                        >
                            {COVER_TYPES.map((type) => (
                                <option key={type} value={type}>
                                    {type}
                                </option>
                            ))}
                        </select>
                    </div>

                    <div className="col-md-6">
                        <label className="form-label">Coverage Limit</label>
                        <input
                            type="number"
                            name="coverageLimit"
                            className="form-control"
                            value={formData.coverageLimit}
                            onChange={handleChange}
                            min="0"
                            required
                        />
                    </div>

                    <div className="col-md-12">
                        <label className="form-label">Description</label>
                        <textarea
                            name="description"
                            className="form-control"
                            rows="3"
                            value={formData.description}
                            onChange={handleChange}
                        />
                    </div>
                </div>

                <div className="mt-3 d-flex gap-2">
                    <button type="submit" className="btn btn-primary">
                        {initialValues ? "Edit Cover" : "Add Cover"}
                    </button>

                    {initialValues && (
                        <button
                            type="button"
                            className="btn btn-outline-secondary"
                            onClick={onCancel}
                        >
                            Cancel
                        </button>
                    )}
                </div>
            </form>
        </div>
    );
}

export default CoverForm;

