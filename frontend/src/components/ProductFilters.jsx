const PRODUCT_TYPES = ["LIFE", "HOME", "TRAVEL", "AUTO"];

function ProductFilters({ filters, onChange, onReset }){
    const handleChange = (e) => {
        const { name, value } = e.target;

        const updatedFilters = {
            ...filters,
            [name]: value,
        };

        console.log("Updated filters:", updatedFilters);

        onChange(updatedFilters);
    };

    return (
        <div className="card p-3 mb-4">
            <div className="row g-3">
                <div className="col-md-3">
                    <label className="from-label">Search by name</label>
                    <input
                        type="text"
                        name="name"
                        className="form-control"
                        placeholder="Example: Travel Safe Plus"
                        value={filters.name}
                        onChange={handleChange}
                    />
                </div>

                <div className="col-md-2">
                    <label className="from-label">Product Type</label>
                    <select
                        name="type"
                        className="from-select"
                        value={filters.type}
                        onChange={handleChange}
                    >
                        <option value="">All Types</option>
                        {PRODUCT_TYPES.map((type) => (
                            <option key={type} value={type}>
                                {type}
                            </option>
                        ))}
                    </select>
                </div>

                <div className="col-md-2">
                    <label className="from-label">Product Status</label>
                    <select 
                        name="active"
                        className="from-select"
                        value={filters.active}
                        onChange={handleChange}
                    >
                        <option value="">All</option>
                        <option value="true">Active</option>
                        <option value="false">Inactive</option>
                    </select>
                </div>

                <div className="col-md-2">
                    <label className="form-label">Min Premium</label>
                    <input
                        type="number"
                        name="minPremium"
                        className="form-control"
                        placeholder="500"
                        value={filters.minPremium}
                        onChange={handleChange}
                        min="0"
                    />
                </div>

                <div className="col-md-2">
                    <label className="form-label">Max Premium</label>
                    <input
                        type="number"
                        name="maxPremium"
                        className="form-control"
                        placeholder="1000"
                        value={filters.maxPremium}
                        onChange={handleChange}
                        min="0"
                    />
                </div>

                <div className="col-md-1 d-flex align-items-end">
                    <button className="btn btn-outline-secondary w-100" onClick={onReset}>
                        Reset
                    </button>
                </div>
                
            </div>
        </div>
    );
}

export default ProductFilters;