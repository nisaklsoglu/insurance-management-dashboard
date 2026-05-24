function CoverTable({ covers=[], onEdit, onDelete }){
    if(!covers.length){
        return (
            <div className="alert alert-info">
                No covers added for this product.
            </div>
        );
    }

    return (
        <div className="card p-3">
            <h5 className="mb-3">Covers</h5>

            <div className="table-responsive">
                <table className="table table-hover">
                    <thead>
                        <tr>
                            <th>Name</th>
                            <th>Type</th>
                            <th>Coverage Limit</th>
                            <th>Description</th>
                            <th style={{ width: "150px" }}>Actions</th>
                        </tr>
                    </thead>

                    <tbody>
                        {covers.map((cover) => (
                            <tr key={cover.id}>
                                <td className="fw-semibold">{cover.name}</td>
                                <td>{cover.coverType}</td>
                                <td>{cover.coverageLimit}</td>
                                <td>{cover.description}</td>
                                <td>
                                    <div className="d-flex gap-2">
                                        <button
                                            className="btn btn-sm btn-outline-warning"
                                            onClick={() => onEdit(cover)}
                                        >
                                            Edit
                                        </button>

                                        <button
                                            className="btn btn-sm btn-outline-danger"
                                            onClick={() => onDelete(cover.id)}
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

export default CoverTable;