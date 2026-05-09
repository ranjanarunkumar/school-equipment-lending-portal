import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import '../styles/Dashboard.css';
import { API_ENDPOINTS } from '../config/api';

function Dashboard({ user }) {
  const [equipment, setEquipment] = useState([]);
  const [search, setSearch] = useState('');
  const [categoryFilter, setCategoryFilter] = useState('');
  const [availabilityFilter, setAvailabilityFilter] = useState('');
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');
  const [borrowing, setBorrowing] = useState(null);
  const navigate = useNavigate();

  useEffect(() => {
    fetchEquipment();
  }, []);

  const fetchEquipment = async () => {
    try {
      setLoading(true);
      const response = await fetch(API_ENDPOINTS.EQUIPMENT.GET_ALL);
      if (response.ok) {
        const data = await response.json();
        setEquipment(data || []);
      } else {
            const errorData = await response.json();
            setError(errorData.error || 'Failed to fetch equipment');
        }
    } catch (err) {
      console.error('Error fetching equipment:', err);
      setError('Error fetching equipment');
    } finally {
      setLoading(false);
    }
  };

onst handleBorrow = async (equipmentId) => {
  try {
    const response = await fetch(API_ENDPOINTS.LENDING.BORROW, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({
        equipmentId: equipmentId,
        userId: user.id,
        notes: ''
      })
    });

      if (response.ok) {
        const record = await response.json();
        setBorrowing(record);
        // Refresh equipment list
        fetchEquipment();
        setError('');
        setTimeout(() => setBorrowing(null), 3000);
      } else {
        const data = await response.json();
        setError(data || 'Failed to borrow equipment');
      }
    } catch (err) {
      console.error('Error borrowing equipment:', err);
      setError('Error borrowing equipment');
    }
  };

  const handleDeleteEquipment = async (id) => {
    try {
      const response = await fetch(API_ENDPOINTS.EQUIPMENT.DELETE(id), {
        method: 'DELETE'
        if (response.ok) {
          setEquipment(equipment.filter(item => item.id !== id));
        } else {
          setError('Failed to delete equipment');
        }
      } catch (err) {
        console.error('Error deleting equipment:', err);
        setError('Error deleting equipment');
      }
    }
  };

  const handleEditEquipment = (id) => {
    navigate(`/edit-equipment/${id}`);
  };

  const filteredEquipment = equipment.filter(item => {
    const matchesSearch = item.name.toLowerCase().includes(search.toLowerCase()) ||
                         item.description?.toLowerCase().includes(search.toLowerCase());
    const matchesCategory = categoryFilter === '' || item.category === categoryFilter;
    const matchesAvailability = availabilityFilter === '' ||
                               (availabilityFilter === 'available' && item.availableQuantity > 0) ||
                               (availabilityFilter === 'unavailable' && item.availableQuantity === 0);
    return matchesSearch && matchesCategory && matchesAvailability;
  });

  const categories = [...new Set(equipment.map(item => item.category))].filter(Boolean);

  if (loading) return <div className="loading">Loading equipment...</div>;

  return (
    <div className="dashboard-container">
      <div className="dashboard-header">
        <h2>Equipment Dashboard</h2>
        {user.role === 'admin' && (
          <button className="btn-primary" onClick={() => navigate('/add-equipment')}>
            + Add Equipment
          </button>
        )}
      </div>

      {error && <div className="error-message">{error}</div>}
      {borrowing && <div className="success-message">✓ Equipment borrowed successfully!</div>}

      <div className="filters-section">
        <div className="filter-group">
          <input
            type="text"
            placeholder="Search equipment..."
            value={search}
            onChange={(e) => setSearch(e.target.value)}
            className="search-input"
          />
        </div>

        <div className="filter-group">
          <label htmlFor="category-filter">Category:</label>
          <select
            id="category-filter"
            value={categoryFilter}
            onChange={(e) => setCategoryFilter(e.target.value)}
            className="filter-select"
          >
            <option value="">All Categories</option>
            {categories.map(category => (
              <option key={category} value={category}>{category}</option>
            ))}
          </select>
        </div>

        <div className="filter-group">
          <label htmlFor="availability-filter">Availability:</label>
          <select
            id="availability-filter"
            value={availabilityFilter}
            onChange={(e) => setAvailabilityFilter(e.target.value)}
            className="filter-select"
          >
            <option value="">All</option>
            <option value="available">Available</option>
            <option value="unavailable">Unavailable</option>
          </select>
        </div>
      </div>

      {filteredEquipment.length === 0 ? (
        <div className="no-results">No equipment found</div>
      ) : (
        <div className="equipment-grid">
          {filteredEquipment.map(item => (
            <div key={item.id} className="equipment-card">
              <div className="card-header">
                <h3>{item.name}</h3>
                <span className={`availability-badge ${item.availableQuantity > 0 ? 'available' : 'unavailable'}`}>
                  {item.availableQuantity > 0 ? 'Available' : 'Unavailable'}
                </span>
              </div>

              <div className="card-body">
                <p><strong>Category:</strong> {item.category}</p>
                <p><strong>Total:</strong> {item.quantity}</p>
                <p><strong>Available:</strong> {item.availableQuantity}/{item.quantity}</p>
                <p><strong>Description:</strong> {item.description || 'N/A'}</p>
              </div>

              <div className="card-footer">
                <button
                  className="btn-borrow"
                  onClick={() => handleBorrow(item.id)}
                  disabled={item.availableQuantity === 0}
                >
                  Borrow
                </button>
                {user.role === 'admin' && (
                  <>
                    <button
                      className="btn-edit"
                      onClick={() => handleEditEquipment(item.id)}
                    >
                      Edit
                    </button>
                    <button
                      className="btn-delete"
                      onClick={() => handleDeleteEquipment(item.id)}
                    >
                      Delete
                    </button>
                  </>
                )}
              </div>
            </div>
          ))}
        </div>
      )}
    </div>
  );
}

export default Dashboard;