import { useEffect, useState } from 'react'
import { useNavigate } from 'react-router-dom'
import { useAuth } from '../context/AuthContext'
import { userApi, adminApi } from '../api/services'
import type { UserProfile } from '../types'

export default function DashboardPage() {
  const { user, logout } = useAuth()
  const navigate = useNavigate()
  const [profile, setProfile] = useState<UserProfile | null>(null)
  const [users, setUsers] = useState<UserProfile[]>([])

  useEffect(() => {
    userApi.getProfile().then(res => setProfile(res.data))

    if (user?.role === 'ADMIN') {
      adminApi.getAllUsers().then(res => setUsers(res.data))
    }
  }, [])

  function handleLogout() {
    logout()
    navigate('/login')
  }

  function handleDelete(id: number) {
    adminApi.deleteUser(id).then(() => {
      setUsers(users.filter(u => u.id !== id))
    })
  }

  return (
    <div style={{ maxWidth: 800, margin: '40px auto', padding: 24 }}>
      <div style={{ display: 'flex', justifyContent: 'space-between' }}>
        <h2>Dashboard</h2>
        <button onClick={handleLogout}>Logout</button>
      </div>

      {profile && (
        <div>
          <p><strong>Name:</strong> {profile.name}</p>
          <p><strong>Email:</strong> {profile.email}</p>
          <p><strong>Role:</strong> {profile.role}</p>
        </div>
      )}

      {user?.role === 'ADMIN' && (
        <div>
          <h3>All Users</h3>
          <table border={1} cellPadding={8}>
            <thead>
              <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Email</th>
                <th>Role</th>
                <th>Action</th>
              </tr>
            </thead>
            <tbody>
              {users.map(u => (
                <tr key={u.id}>
                  <td>{u.id}</td>
                  <td>{u.name}</td>
                  <td>{u.email}</td>
                  <td>{u.role}</td>
                  <td>
                    <button onClick={() => handleDelete(u.id)}>Delete</button>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      )}

      {user?.role === 'USER' && (
        <p>You have standard user access.</p>
      )}
    </div>
  )
}
