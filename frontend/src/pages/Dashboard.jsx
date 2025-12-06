import { useState, useEffect } from 'react';
import { getDashboardStats } from '../services/api';

function Dashboard() {
  const [stats, setStats] = useState(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    loadStats();
  }, []);

  const loadStats = async () => {
    try {
      const response = await getDashboardStats();
      setStats(response.data);
    } catch (error) {
      console.error('Error loading stats:', error);
    } finally {
      setLoading(false);
    }
  };

  if (loading) return <div className="loading">Loading dashboard...</div>;

  return (
    <div>
      <div className="page-header">
        <h2>Dashboard</h2>
        <p>Overview of your ERP system</p>
      </div>

      <div className="stats-grid">
        <div className="stat-card">
          <h3>Total Products</h3>
          <div className="stat-value">{stats?.totalProducts || 0}</div>
          <div className="stat-label">In Inventory</div>
        </div>

        <div className="stat-card">
          <h3>Total Customers</h3>
          <div className="stat-value">{stats?.totalCustomers || 0}</div>
          <div className="stat-label">Registered</div>
        </div>

        <div className="stat-card">
          <h3>Total Orders</h3>
          <div className="stat-value">{stats?.totalOrders || 0}</div>
          <div className="stat-label">All Time</div>
        </div>

        <div className="stat-card">
          <h3>Pending Orders</h3>
          <div className="stat-value">{stats?.pendingOrders || 0}</div>
          <div className="stat-label">Need Attention</div>
        </div>

        <div className="stat-card">
          <h3>Total Employees</h3>
          <div className="stat-value">{stats?.totalEmployees || 0}</div>
          <div className="stat-label">Active</div>
        </div>

        <div className="stat-card">
          <h3>Low Stock Items</h3>
          <div className="stat-value">{stats?.lowStockProducts || 0}</div>
          <div className="stat-label">Need Restock</div>
        </div>

        <div className="stat-card">
          <h3>Total Revenue</h3>
          <div className="stat-value">${stats?.totalRevenue?.toFixed(2) || '0.00'}</div>
          <div className="stat-label">All Time Sales</div>
        </div>
      </div>

      <div className="card">
        <div className="card-header">
          <h3>Quick Actions</h3>
        </div>
        <div style={{ display: 'flex', gap: '10px', flexWrap: 'wrap' }}>
          <a href="/products/new" className="btn btn-primary">+ Add Product</a>
          <a href="/customers/new" className="btn btn-primary">+ Add Customer</a>
          <a href="/orders/new" className="btn btn-primary">+ Create Order</a>
          <a href="/employees/new" className="btn btn-primary">+ Add Employee</a>
        </div>
      </div>
    </div>
  );
}

export default Dashboard;
