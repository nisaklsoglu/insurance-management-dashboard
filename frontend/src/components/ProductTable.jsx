import { Link } from "react-router-dom"

function ProductTable({ products = [], onDelete, onStatusChange }) {
    if(!products || products.length == 0){
        return(
            <div className="alert alert-info">
                No products found.
            </div>
        );
    }

    return(
        <div className="card p-3">
            <div className="table-responsive">
                <table className="table table-hover">
                    <thead>
                        <tr>
                            <th>Name</th>
                            <th>Type</th>
                            <th>Base Premium</th>
                            <th>Status</th>
                            <th style={{ width: "280px" }}>Actions</th>
                        </tr>
                    </thead>

                    <tbody>
                        {products.map((product) => (
                            <tr key={product.id}>
                                <td className="fw-semibold">{product.name}</td>
                                <td>{product.productType}</td>
                                <td>{product.basePremium}</td>
                                <td>
                                    <div className="d-flex align-items-center gap-2">
                                        <label className="switch">
                                            <input
                                                type="checkbox"
                                                checked={product.active}
                                                onChange={() =>
                                                    onStatusChange(product.id, !product.active)
                                                }
                                            />
                                            <span className="slider"></span>
                                        </label>

                                        <span className="small">
                                            {product.active ? "Active" : "Inactive"}
                                        </span>
                                    </div>
                                </td>

                                <td>
                                    <div className="d-flex gap-2 flex-wrap">
                                        <Link
                                            to={`/products/${product.id}`}
                                            className="btn btn-sm btn-outline-primary"
                                        >
                                            View
                                        </Link>

                                        <Link
                                            to={`/products/${product.id}/edit`}
                                            className="btn btn-sm btn-outline-warning"
                                        >
                                            Edit
                                        </Link>

                                        <button
                                            className="btn btn-sm btn-outline-danger"
                                            onClick={() => onDelete(product.id)}
                                        >
                                            Delete
                                        </button>
                                    </div>
                                </td>
                            </tr>
                        ))}
                    </tbody>
                </table>
            </div>
        </div>
    );
}

export default ProductTable;