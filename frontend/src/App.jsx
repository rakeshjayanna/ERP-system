import { BrowserRouter as Router, Routes, Route, Link, useLocation } from 'react-router-dom';
import Dashboard from './pages/Dashboard';
import Products from './pages/Products';
import ProductForm from './pages/ProductForm';
import Customers from './pages/Customers';
import CustomerForm from './pages/CustomerForm';
import Orders from './pages/Orders';
import OrderForm from './pages/OrderForm';
import Employees from './pages/Employees';
import EmployeeForm from './pages/EmployeeForm';
import Departments from './pages/Departments';

function Sidebar() {
  const location = useLocation();
  
  const isActive = (path) => location.pathname === path ? 'active' : '';
  
  return (
    <div className="sidebar">
      <h1>🏢 ERP System</h1>
      <nav>
        <Link to="/" className={isActive('/')}>📊 Dashboard</Link>
        <Link to="/products" className={isActive('/products')}>📦 Products</Link>
        <Link to="/customers" className={isActive('/customers')}>👥 Customers</Link>
        <Link to="/orders" className={isActive('/orders')}>🛒 Orders</Link>
        <Link to="/employees" className={isActive('/employees')}>👨‍💼 Employees</Link>
        <Link to="/departments" className={isActive('/departments')}>🏛️ Departments</Link>
      </nav>
    </div>
  );
}

function App() {
  return (
    <Router>
      <div className="app">
        <Sidebar />
        <div className="main-content">
          <Routes>
            <Route path="/" element={<Dashboard />} />
            <Route path="/products" element={<Products />} />
            <Route path="/products/new" element={<ProductForm />} />
            <Route path="/products/edit/:id" element={<ProductForm />} />
            <Route path="/customers" element={<Customers />} />
            <Route path="/customers/new" element={<CustomerForm />} />
            <Route path="/customers/edit/:id" element={<CustomerForm />} />
            <Route path="/orders" element={<Orders />} />
            <Route path="/orders/new" element={<OrderForm />} />
            <Route path="/employees" element={<Employees />} />
            <Route path="/employees/new" element={<EmployeeForm />} />
            <Route path="/employees/edit/:id" element={<EmployeeForm />} />
            <Route path="/departments" element={<Departments />} />
          </Routes>
        </div>
      </div>
    </Router>
  );
}

export default App;
