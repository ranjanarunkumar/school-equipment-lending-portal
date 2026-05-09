const API_BASE_URL = process.env.REACT_APP_API_URL || 'http://localhost:8080';

export const API_ENDPOINTS = {
  AUTH: {
    LOGIN: `${API_BASE_URL}/api/auth/login`,
    REGISTER: `${API_BASE_URL}/api/auth/register`
  },
  EQUIPMENT: {
    GET_ALL: `${API_BASE_URL}/api/equipment`,
    GET_BY_ID: (id) => `${API_BASE_URL}/api/equipment/${id}`,
    CREATE: `${API_BASE_URL}/api/equipment`,
    UPDATE: (id) => `${API_BASE_URL}/api/equipment/${id}`,
    DELETE: (id) => `${API_BASE_URL}/api/equipment/${id}`
  },
  LENDING: {
    BORROW: `${API_BASE_URL}/api/lending/borrow`,
    RETURN: (id) => `${API_BASE_URL}/api/lending/return/${id}`,
    GET_USER_RECORDS: (userId) => `${API_BASE_URL}/api/lending/user/${userId}`,
    GET_ALL_RECORDS: `${API_BASE_URL}/api/lending`
  }
};