import api from './axios';

// ---- Auth ----
export const signup = (data) => api.post('/auth/signup', data);
export const login = (data) => api.post('/auth/login', data);

// ---- Rooms (public) ----
export const getRooms = (params) => api.get('/rooms', { params });
export const getRoom = (id) => api.get(`/rooms/${id}`);

// ---- Bookings (authenticated) ----
export const createBooking = (data) => api.post('/bookings', data);
export const getMyBookings = () => api.get('/bookings/my');
export const cancelBooking = (id) => api.put(`/bookings/${id}/cancel`);

// ---- Payments ----
export const payForBooking = (data) => api.post('/payments', data);
export const getPaymentForBooking = (bookingId) => api.get(`/payments/booking/${bookingId}`);

// ---- Admin ----
export const adminGetRooms = () => api.get('/admin/rooms');
export const adminCreateRoom = (data) => api.post('/admin/rooms', data);
export const adminUpdateRoom = (id, data) => api.put(`/admin/rooms/${id}`, data);
export const adminDeleteRoom = (id) => api.delete(`/admin/rooms/${id}`);
export const adminGetBookings = () => api.get('/admin/bookings');
export const adminUpdateBookingStatus = (id, status) =>
  api.put(`/admin/bookings/${id}/status`, { status });
