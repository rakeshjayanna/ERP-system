# ERP System

A full-stack enterprise resource planning system that helps businesses manage their day-to-day operations. Built with Spring Boot for the backend and React for the frontend.

## What is this?

This is a comprehensive business management system that handles:
- **Product inventory** - Keep track of what you have in stock
- **Customer information** - Store and manage customer details
- **Order processing** - Handle orders from start to finish with automatic stock updates
- **Employee records** - Manage your workforce and departments
- **Real-time analytics** - See your business stats at a glance

The system automatically updates inventory when orders are placed, tracks pending orders, alerts you when stock is low, and calculates your total revenue.

## Technology Stack

**Backend:**
- Java 21 with Spring Boot 3.2
- MySQL database with Hibernate/JPA
- RESTful API architecture
- Maven for dependency management

**Frontend:**
- React 18 with modern hooks
- React Router for navigation
- Axios for API communication
- Vite for fast development

## Getting Started

You'll need Java 21, MySQL 8.0, and Node.js 18+ installed on your system.

**1. Set up the database**

Start MySQL and update the password in `src/main/resources/application.properties`:
```properties
spring.datasource.password=your_password_here
```

**2. Run the backend**

```bash
cd ERP
mvn spring-boot:run
```

The API will be available at http://localhost:8080

**3. Run the frontend**

```bash
cd frontend
npm install
npm run dev
```

Open http://localhost:3000 in your browser.

## How it works

The backend exposes REST APIs that the frontend consumes. When you create an order through the UI:
1. React sends a POST request to the backend
2. The backend validates the order (checks if product exists, sufficient stock)
3. It calculates the total amount (price × quantity)
4. Updates the product stock automatically
5. Saves the order to the database
6. Returns the result to the frontend

All database operations use transactions, so if anything goes wrong, everything rolls back cleanly.

## Project Structure

```
├── src/main/java/com/erp/
│   ├── controller/     - REST API endpoints
│   ├── service/        - Business logic
│   ├── repository/     - Database operations
│   ├── entity/         - Database models
│   └── dto/            - Data transfer objects
├── frontend/
│   └── src/
│       ├── pages/      - React components
│       └── services/   - API integration
└── README.md
```

## Key Features

**Dashboard**
- Shows totals for products, customers, orders, employees
- Displays pending orders that need attention
- Alerts for low stock items
- Calculates total revenue from all sales

**Product Management**
- Add, edit, or delete products
- Track stock levels with color-coded indicators
- Organize by categories
- Unique SKU for each product

**Order Management**
- Create orders by selecting customer and product
- Automatic stock deduction when order is placed
- Track order status (Pending → Confirmed → Shipped → Delivered)
- Restore stock if order is cancelled
- View order history by customer

**Customer & Employee Management**
- Store customer contact details and addresses
- Maintain employee records with department assignments
- Track salaries and joining dates

## API Endpoints

All endpoints are at `http://localhost:8080/api/`

- Dashboard: `GET /dashboard/stats`
- Products: `/products` - standard CRUD operations
- Customers: `/customers` - standard CRUD operations
- Orders: `/orders` - create, list, update status
- Employees: `/employees` - standard CRUD operations
- Departments: `/departments` - standard CRUD operations

The API uses standard HTTP methods (GET, POST, PUT, DELETE) and returns JSON.

## Database Design

The system uses five main tables:
- **products** - inventory items with pricing and stock
- **customers** - customer contact information
- **orders** - order records linking customers to products
- **employees** - employee records with department references
- **departments** - organizational departments

Orders have foreign keys to both customers and products, creating proper relationships. The system maintains referential integrity through JPA annotations.

## What I Learned

Building this taught me:
- How to design a RESTful API from scratch
- Managing database relationships with JPA
- Transaction management for data consistency
- Building a React app that talks to a backend
- Component-based UI design
- Handling state and side effects in React
- Error handling both frontend and backend

## Future Improvements

Things I'd add next:
- User authentication with JWT tokens
- Role-based access (admin, manager, employee)
- Pagination for large data lists
- Export reports to PDF or Excel
- Email notifications for low stock
- Charts and graphs for better analytics
- Search and filter functionality

## Contributing

This is a personal learning project, but feel free to fork it and experiment!

## License

Open source - use it however you want for learning purposes.

---

Built as a full-stack portfolio project to demonstrate enterprise application development skills.
