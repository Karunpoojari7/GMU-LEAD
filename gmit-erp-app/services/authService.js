// services/authService.js
import axiosInstance from '../lib/axios';

class AuthService {
  async login(email, password, rememberMe) {
    try {
      const response = await axiosInstance.post('/auth/login', {
        email,
        password,
        rememberMe
      });
      
      // Only store rememberMe preference, cookies handled automatically
      if (rememberMe) {
        localStorage.setItem('rememberMe', 'true');
      } else {
        sessionStorage.setItem('rememberMe', 'false');
      }
      
      return response.data;
    } catch (error) {
      throw error;
    }
  }
  
  async getCurrentUser() {
    try {
      const response = await axiosInstance.get('/auth/me');
      return response.data;
    } catch (error) {
      throw error;
    }
  }
  
  async logout() {
    try {
      const response = await axiosInstance.post('/auth/logout');
      this.clearStorage();
      return response.data;
    } catch (error) {
      this.clearStorage();
      throw error;
    }
  }
  
  clearStorage() {
    localStorage.removeItem('rememberMe');
    localStorage.removeItem('user');
    localStorage.removeItem('isAuthenticated');
    localStorage.removeItem('role');
    sessionStorage.clear();
  }
  
  getErrorMessage(error) {
    if (error.response?.data?.message) {
      return error.response.data.message;
    }
    if (error.response?.data?.error) {
      return error.response.data.error;
    }
    if (error.message) {
      return error.message;
    }
    return 'Something Went Wrong';
  }
}

export default new AuthService();