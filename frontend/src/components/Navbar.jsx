import { Link } from "react-router-dom"

function Navbar() {
    return (
        <nav className="navbar navbar-expand-lg admin-navbar">
            <div className="container">
                <Link className="navbar-brand fw-bold" to="/products">
                    SafeHavan Admin
                </Link>

                <div className="navbar-nav ms-auto">
                    <Link className="nav-link" to="/products">
                        Products
                    </Link>
                    <Link className="nav-link" to="/products/new">
                        New Product
                    </Link>
                </div>
            </div>
        </nav>
    );
}

export default Navbar;