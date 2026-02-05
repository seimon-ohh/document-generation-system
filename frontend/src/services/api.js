import axios from 'axios';

const API_BASE_URL = process.env.REACT_APP_API_URL || 'http://localhost:8080/api';

const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

// Templates
export const templateApi = {
  getAll: () => api.get('/templates'),
  getById: (id) => api.get(`/templates/${id}`),
  create: (data) => api.post('/templates', data),
  update: (id, data) => api.put(`/templates/${id}`, data),
  delete: (id) => api.delete(`/templates/${id}`),
  duplicate: (id, newName, createdBy) => 
    api.post(`/templates/${id}/duplicate`, null, { params: { newName, createdBy } }),
};

// Building Blocks
export const buildingBlockApi = {
  getAll: (params) => api.get('/building-blocks', { params }),
  getById: (id) => api.get(`/building-blocks/${id}`),
  create: (data) => api.post('/building-blocks', data),
  update: (id, data) => api.put(`/building-blocks/${id}`, data),
  delete: (id) => api.delete(`/building-blocks/${id}`),
  incrementUsage: (id) => api.post(`/building-blocks/${id}/increment-usage`),
};

// Products
export const productApi = {
  getAll: () => api.get('/products'),
  getById: (id) => api.get(`/products/${id}`),
  getBatch: (ids) => api.post('/products/batch', ids),
};

// Approvals
export const approvalApi = {
  getAll: () => api.get('/approvals'),
  getById: (id) => api.get(`/approvals/${id}`),
  create: (data) => api.post('/approvals', data),
  approve: (id, stepId, data) => api.post(`/approvals/${id}/steps/${stepId}/approve`, data),
  reject: (id, stepId, data) => api.post(`/approvals/${id}/steps/${stepId}/reject`, data),
};

// Document Generation
export const generationApi = {
  getAll: () => api.get('/generation/jobs'),
  getById: (id) => api.get(`/generation/jobs/${id}`),
  create: (data) => api.post('/generation/jobs', data),
  cancel: (id) => api.post(`/generation/jobs/${id}/cancel`),
};

export default api;
