import axios from 'axios';
import { getToken } from '../auth/authStorage.js';

const API_BASE_URL = import.meta.env.VITE_API_BASE_URL ?? 'http://localhost:8080/api/v1';

const apiClient = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

apiClient.interceptors.request.use((config) => {
  const token = getToken();

  if (token) {
    config.headers.Authorization = `Bearer ${token}`;
  }

  return config;
});

export function extractErrorMessage(error) {
  if (!error.response) {
    return 'Backend is not reachable. Start Spring Boot on http://localhost:8080 and check CORS.';
  }

  const responseData = error.response?.data;

  if (typeof responseData === 'string') {
    return responseData;
  }

  return (
    responseData?.message ||
    responseData?.error ||
    responseData?.data?.message ||
    error.message ||
    'Something went wrong. Please try again.'
  );
}

export default apiClient;
