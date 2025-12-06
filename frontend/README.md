# Frontend - React Application

This is the user interface for the ERP system, built with React.

## What's included

- Dashboard with live stats
- Product inventory management
- Customer database
- Order tracking system
- Employee and department management

Built with React 18, React Router for navigation, and Axios to talk to the backend API.

## Running it

```bash
cd frontend
npm install
npm run dev
```

Opens at http://localhost:3000 and connects to the backend at http://localhost:8080

## 📱 Pages

### Dashboard (`/`)
- Statistics cards showing:
  - Total Products, Customers, Orders
  - Pending Orders, Employees
  - Low Stock Items, Total Revenue
- Quick action buttons

### Products (`/products`)
- List all products with pagination-ready design
- Add new product (`/products/new`)
- Edit existing product (`/products/edit/:id`)
- Delete products
- Color-coded low stock indicators

### Customers (`/customers`)
- Customer list with contact details
- Add new customer (`/customers/new`)
- Edit customer (`/customers/edit/:id`)
- Delete customers

### Orders (`/orders`)
- Order list with customer and product info
- Create new order (`/orders/new`)
- Update order status dropdown
- Status badges with color coding

### Employees (`/employees`)
- Employee list with department info
- Add new employee (`/employees/new`)
- Edit employee (`/employees/edit/:id`)
- Delete employees

### Departments (`/departments`)
- Department list
- Inline add department form
- Delete departments

## 🎨 UI Features

- **Gradient Sidebar** - Modern purple gradient navigation
- **Responsive Design** - Works on all screen sizes
- **Hover Effects** - Smooth animations and transitions
- **Status Badges** - Color-coded order statuses
- **Form Validation** - Client-side validation
- **Empty States** - Helpful messages when no data
- **Loading States** - User feedback during API calls

## 📁 Project Structure

```
frontend/
├── public/
├── src/
│   ├── pages/
│   │   ├── Dashboard.jsx
│   │   ├── Products.jsx
│   │   ├── ProductForm.jsx
│   │   ├── Customers.jsx
│   │   ├── CustomerForm.jsx
│   │   ├── Orders.jsx
│   │   ├── OrderForm.jsx
│   │   ├── Employees.jsx
│   │   ├── EmployeeForm.jsx
│   │   └── Departments.jsx
│   ├── services/
│   │   └── api.js
│   ├── App.jsx
│   ├── main.jsx
│   └── index.css
├── index.html
├── package.json
└── vite.config.js
```

## 🔌 API Integration

All API calls are centralized in `src/services/api.js`:

```javascript
// Example: Get all products
import { getAllProducts } from './services/api';

const response = await getAllProducts();
console.log(response.data);
```

## 🎯 Development Tips

1. **Make sure backend is running** on port 8080
2. **Install dependencies** before first run
3. **Check browser console** for errors
4. **Use React DevTools** for debugging

## 🚀 Build for Production

```bash
npm run build
```

This creates optimized files in the `dist/` directory.

## 🔄 Proxy Configuration

Vite is configured to proxy API requests:

```javascript
// vite.config.js
proxy: {
  '/api': {
    target: 'http://localhost:8080',
    changeOrigin: true,
  }
}
```

## 📝 Component Examples

### Using API in Components

```javascript
import { useState, useEffect } from 'react';
import { getAllProducts } from '../services/api';

function Products() {
  const [products, setProducts] = useState([]);
  
  useEffect(() => {
    const loadProducts = async () => {
      const response = await getAllProducts();
      setProducts(response.data);
    };
    loadProducts();
  }, []);
  
  return (
    <div>
      {products.map(product => (
        <div key={product.id}>{product.name}</div>
      ))}
    </div>
  );
}
```

## 🎨 Customization

### Colors
Edit the gradient in `src/index.css`:

```css
.sidebar {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
}
```

### Styling
All styles are in `src/index.css` - easy to customize!

## ✅ Features Checklist

- ✅ Dashboard with stats
- ✅ Product CRUD
- ✅ Customer CRUD
- ✅ Order management
- ✅ Employee CRUD
- ✅ Department management
- ✅ Form validation
- ✅ Error handling
- ✅ Loading states
- ✅ Responsive design
- ✅ Status badges
- ✅ Delete confirmations

## 🐛 Troubleshooting

**API not connecting?**
- Check backend is running on port 8080
- Check CORS is enabled in backend
- Check browser console for errors

**Blank page?**
- Check browser console
- Verify all dependencies installed
- Check React version compatibility

**Styling issues?**
- Clear browser cache
- Check CSS file imported in main.jsx

---

**Built with ❤️ using React + Vite**
