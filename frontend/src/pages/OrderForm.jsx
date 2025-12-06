import { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import { createOrder, getAllCustomers, getAllProducts } from '../services/api';

function OrderForm() {
  const navigate = useNavigate();
  const [customers, setCustomers] = useState([]);
  const [products, setProducts] = useState([]);
  const [formData, setFormData] = useState({
    customer: { id: '' },
    product: { id: '' },
    quantity: '',
    status: 'PENDING'
  });

  useEffect(() => {
    loadData();
  }, []);

  const loadData = async () => {
    try {
      const [customersRes, productsRes] = await Promise.all([
        getAllCustomers(),
        getAllProducts()
      ]);
      setCustomers(customersRes.data);
      setProducts(productsRes.data);
    } catch (error) {
      alert('Error loading data');
    }
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      await createOrder(formData);
      navigate('/orders');
    } catch (error) {
      alert('Error creating order: ' + error.response?.data?.message || error.message);
    }
  };

  const handleChange = (e) => {
    const { name, value } = e.target;
    if (name === 'customerId') {
      setFormData({ ...formData, customer: { id: parseInt(value) } });
    } else if (name === 'productId') {
      setFormData({ ...formData, product: { id: parseInt(value) } });
    } else {
      setFormData({ ...formData, [name]: value });
    }
  };

  return (
    <div>
      <div className="page-header">
        <h2>Create New Order</h2>
        <p>Fill in the order details</p>
      </div>

      <div className="card">
        <form onSubmit={handleSubmit}>
          <div className="form-group">
            <label>Customer *</label>
            <select
              name="customerId"
              value={formData.customer.id}
              onChange={handleChange}
              required
            >
              <option value="">Select Customer</option>
              {customers.map((customer) => (
                <option key={customer.id} value={customer.id}>
                  {customer.name} ({customer.email})
                </option>
              ))}
            </select>
          </div>

          <div className="form-group">
            <label>Product *</label>
            <select
              name="productId"
              value={formData.product.id}
              onChange={handleChange}
              required
            >
              <option value="">Select Product</option>
              {products.map((product) => (
                <option key={product.id} value={product.id}>
                  {product.name} (${product.price} - Stock: {product.quantity})
                </option>
              ))}
            </select>
          </div>

          <div className="form-group">
            <label>Quantity *</label>
            <input
              type="number"
              name="quantity"
              min="1"
              value={formData.quantity}
              onChange={handleChange}
              required
            />
          </div>

          <div className="form-group">
            <label>Status</label>
            <select
              name="status"
              value={formData.status}
              onChange={handleChange}
            >
              <option value="PENDING">PENDING</option>
              <option value="CONFIRMED">CONFIRMED</option>
            </select>
          </div>

          <div className="form-actions">
            <button type="submit" className="btn btn-primary">
              Create Order
            </button>
            <button 
              type="button" 
              className="btn btn-secondary"
              onClick={() => navigate('/orders')}
            >
              Cancel
            </button>
          </div>
        </form>
      </div>
    </div>
  );
}

export default OrderForm;
