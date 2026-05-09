import React from 'react';
import { Link, useNavigate } from 'react-router-dom';
import '../styles/Navigation.css';

function Navigation({ user, onLogout }) {
  const navigate = useNavigate();

  const handleLogout = () => {
    onLogout();
    navigate('/login');
  };

  return (
    <nav className="navbar">
      <div className="navbar-container">
        <Link to="/dashboard" className="navbar-logo">
          📚 Equipment Portal
        </Link>

        <div className="navbar-menu">
          <Link to="/dashboard" className="nav-link">Dashboard</Link>
          <Link to="/my-borrowings" className="nav-link">My Borrowings</Link>
          {user && user.role === 'admin' && (
            <Link to="/add-equipment" className="nav-link admin-link">Manage Equipment</Link>
          )}

          <div className="user-info">
            <span className="username">{user && user.username}</span>
            <span className={`role-badge ${user && user.role}`}>{user && user.role}</span>
            <button className="btn-logout" onClick={handleLogout}>Logout</button>
          </div>
        </div>
      </div>
    </nav>
  );
}

export default Navigation;