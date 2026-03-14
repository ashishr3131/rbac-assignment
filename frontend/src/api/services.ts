import apiClient from './client'
import type { LoginRequest, RegisterRequest } from '../types'

export const authApi = {
  login: (data: LoginRequest) =>
    apiClient.post('/auth/login', data).then(res => res.data),

  register: (data: RegisterRequest) =>
    apiClient.post('/auth/register', data).then(res => res.data),
}

export const userApi = {
  getProfile: () =>
    apiClient.get('/user/profile').then(res => res.data),
}

export const adminApi = {
  getAllUsers: () =>
    apiClient.get('/admin/users').then(res => res.data),

  deleteUser: (id: number) =>
    apiClient.delete(`/admin/users/${id}`).then(res => res.data),
}
