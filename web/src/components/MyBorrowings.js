import React, { useState, useEffect } from 'react';
import '../styles/MyBorrowings.css';

function MyBorrowings({ user }) {
  const [records, setRecords] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');

  useEffect(() => {
    if (user && user.id) {
      fetchBorrowingRecords();
    }
  }, [user?.id]);

  const fetchBorrowingRecords = async () => {
     try {
       setLoading(true);
       const response = await fetch(API_ENDPOINTS.LENDING.GET_USER_RECORDS(user.id));
      if (response.ok) {
        const data = await response.json();
        setRecords(data || []);
      } else {
        setError('Failed to load borrowing records');
      }
    } catch (err) {
      console.error('Error fetching records:', err);
      setError('Error loading records');
    } finally {
      setLoading(false);
    }
  };

  const handleReturn = async (recordId) => {
    try {
      const response = await fetch(API_ENDPOINTS.LENDING.RETURN(recordId), {
        method: 'POST'
      });

      if (response.ok) {
        fetchBorrowingRecords();
      } else {
        setError('Failed to return equipment');
      }
    } catch (err) {
      console.error('Error returning equipment:', err);
      setError('Error returning equipment');
    }
  };

  if (loading) return <div className="loading">Loading borrowing records...</div>;

  const activeRecords = records.filter(r => r.status === 'active');
  const returnedRecords = records.filter(r => r.status === 'returned');

  return (
    <div className="borrowings-container">
      <h2>My Borrowings</h2>

      {error && <div className="error-message">{error}</div>}

      <div className="borrowings-section">
        <h3>Active Borrowings ({activeRecords.length})</h3>
        {activeRecords.length === 0 ? (
          <p className="no-records">You haven't borrowed any equipment yet.</p>
        ) : (
          <div className="records-table">
            <table>
              <thead>
                <tr>
                  <th>Equipment</th>
                  <th>Borrowing Date</th>
                  <th>Status</th>
                  <th>Action</th>
                </tr>
              </thead>
              <tbody>
                {activeRecords.map(record => (
                  <tr key={record.id}>
                    <td>{record.equipmentName}</td>
                    <td>{new Date(record.lendDate).toLocaleDateString()}</td>
                    <td><span className="status-badge active">{record.status}</span></td>
                    <td>
                      <button
                        className="btn-return"
                        onClick={() => handleReturn(record.id)}
                      >
                        Return
                      </button>
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        )}
      </div>

      <div className="borrowings-section">
        <h3>Returned Items ({returnedRecords.length})</h3>
        {returnedRecords.length === 0 ? (
          <p className="no-records">No returned equipment.</p>
        ) : (
          <div className="records-table">
            <table>
              <thead>
                <tr>
                  <th>Equipment</th>
                  <th>Borrowed Date</th>
                  <th>Returned Date</th>
                  <th>Status</th>
                </tr>
              </thead>
              <tbody>
                {returnedRecords.map(record => (
                  <tr key={record.id}>
                    <td>{record.equipmentName}</td>
                    <td>{new Date(record.lendDate).toLocaleDateString()}</td>
                    <td>{new Date(record.returnDate).toLocaleDateString()}</td>
                    <td><span className="status-badge returned">{record.status}</span></td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        )}
      </div>
    </div>
  );
}

export default MyBorrowings;