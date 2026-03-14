import React, { createContext, useContext, useState } from 'react'
import { authApi } from '../api/services'
import type { AuthResponse, LoginRequest, RegisterRequest } from '../types'

interface AuthContextType {
  user: AuthResponse | null
  login: (data: LoginRequest) => Promise<void>
  register: (data: RegisterRequest) => Promise<void>
  logout: () => void
}

const AuthContext = createContext<AuthContextType | null>(null)

export function AuthProvider({ children }: { children: React.ReactNode }) {
  const [user, setUser] = useState<AuthResponse | null>(() => {
    const stored = localStorage.getItem('user')
    return stored ? JSON.parse(stored) : null
  })

  async function login(data: LoginRequest) {
    const res = await authApi.login(data)
    localStorage.setItem('token', res.token)
    localStorage.setItem('user', JSON.stringify(res))
    setUser(res)
  }

  async function register(data: RegisterRequest) {
    const res = await authApi.register(data)
    localStorage.setItem('token', res.token)
    localStorage.setItem('user', JSON.stringify(res))
    setUser(res)
  }

  function logout() {
    localStorage.removeItem('token')
    localStorage.removeItem('user')
    setUser(null)
  }

  return (
    <AuthContext.Provider value={{ user, login, register, logout }}>
      {children}
    </AuthContext.Provider>
  )
}

export function useAuth() {
  const ctx = useContext(AuthContext)
  if (!ctx) throw new Error('useAuth must be used inside AuthProvider')
  return ctx
}
