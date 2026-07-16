import { createContext, useContext, useState, useCallback } from 'react';
import * as api from '../api/endpoints';

const AuthContext = createContext(null);

export function AuthProvider({ children }) {
  const [user, setUser] = useState(() => {
    const stored = localStorage.getItem('hrs_user');
    return stored ? JSON.parse(stored) : null;
  });
  const [error, setError] = useState('');

  const persist = (data) => {
    localStorage.setItem('hrs_token', data.token);
    const userData = { id: data.id, name: data.name, email: data.email, role: data.role };
    localStorage.setItem('hrs_user', JSON.stringify(userData));
    setUser(userData);
  };

  const doLogin = useCallback(async (email, password) => {
    setError('');
    try {
      const res = await api.login({ email, password });
      persist(res.data);
      return true;
    } catch (err) {
      setError(err.response?.data?.message || 'Login failed. Check your credentials.');
      return false;
    }
  }, []);

  const doSignup = useCallback(async (name, email, password, phone) => {
    setError('');
    try {
      const res = await api.signup({ name, email, password, phone });
      persist(res.data);
      return true;
    } catch (err) {
      const data = err.response?.data;
      const msg = data?.message || (data && Object.values(data)[0]) || 'Signup failed.';
      setError(msg);
      return false;
    }
  }, []);

  const logout = useCallback(() => {
    localStorage.removeItem('hrs_token');
    localStorage.removeItem('hrs_user');
    setUser(null);
  }, []);

  const isAdmin = user?.role === 'ROLE_ADMIN';

  return (
    <AuthContext.Provider value={{ user, error, setError, doLogin, doSignup, logout, isAdmin }}>
      {children}
    </AuthContext.Provider>
  );
}

export const useAuth = () => useContext(AuthContext);
