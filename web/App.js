import React, { useState, useEffect } from 'react';
import { BrowserRouter as Router, Routes, Route, Navigate } from 'react-router-dom';
import Login from './components/Login';
import Register from './components/Register';
import Dashboard from './components/Dashboard';
import MyBorrowings from './components/MyBorrowings';
import Navigation from './components/Navigation';
import EquipmentForm from './components/EquipmentForm';
import './styles/App.css';

function App() {
  const [isLoggedIn, setIsLoggedIn] = useState(false);
  const [currentUser, setCurrentUser] = useState(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const savedUser = localStorage.getItem('currentUser');
    if (savedUser) {
      try {
        setCurrentUser(JSON.parse(savedUser));
        setIsLoggedIn(true);
      } catch (e) {
        console.error('Invalid stored user data:', e);
        localStorage.removeItem('currentUser');
      }
    }
    setLoading(false);
  }, []);

  const handleLogin = (user) => {
    setCurrentUser(user);
    setIsLoggedIn(true);
    localStorage.setItem('currentUser', JSON.stringify(user));
  };

  const handleLogout = () => {
    setCurrentUser(null);
    setIsLoggedIn(false);
    localStorage.removeItem('currentUser');
  };

  if (loading) return <div className="loading">Loading...</div>;

  return (
    <Router>
      <div className="App">
        {isLoggedIn && <Navigation user={currentUser} onLogout={handleLogout} />}
        <Routes>
          <Route path="/login" element={isLoggedIn ? <Navigate to="/dashboard" /> : <Login onLogin={handleLogin} />} />
          <Route path="/register" element={isLoggedIn ? <Navigate to="/dashboard" /> : <Register onRegister={handleLogin} />} />
          <Route path="/dashboard" element={isLoggedIn ? <Dashboard user={currentUser} /> : <Navigate to="/login" />} />
          <Route path="/my-borrowings" element={isLoggedIn ? <MyBorrowings user={currentUser} /> : <Navigate to="/login" />} />
          <Route path="/add-equipment" element={isLoggedIn && currentUser?.role === 'admin' ? <EquipmentForm /> : <Navigate to="/dashboard" />} />
          <Route path="/edit-equipment/:id" element={isLoggedIn && currentUser?.role === 'admin' ? <EquipmentForm /> : <Navigate to="/dashboard" />} />
          <Route path="/" element={<Navigate to={isLoggedIn ? "/dashboard" : "/login"} />} />
        </Routes>
      </div>
    </Router>
  );
}

export default App;