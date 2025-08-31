# 🛍️ Full-Stack E-Commerce Application

A modern, scalable e-commerce platform built with **Spring Boot (Java)** backend and **Next.js (React)** frontend.

## 🏗️ Architecture

- **Backend**: Spring Boot 3.2.0 with Java 17
- **Frontend**: Next.js 14 with React 18
- **Database**: PostgreSQL
- **Authentication**: JWT-based with Spring Security
- **Payment**: Stripe integration
- **State Management**: Zustand
- **Styling**: Tailwind CSS + shadcn/ui components
- **Animations**: Framer Motion

## 🚀 Features

### Backend (Spring Boot)
- ✅ User authentication & authorization (JWT)
- ✅ Product management (CRUD operations)
- ✅ Shopping cart functionality
- ✅ Order management
- ✅ Payment processing (Stripe)
- ✅ RESTful API endpoints
- ✅ Data validation & error handling
- ✅ CORS configuration
- ✅ PostgreSQL integration with JPA

### Frontend (Next.js)
- ✅ Modern, responsive UI
- ✅ User registration & login
- ✅ Product browsing & search
- ✅ Shopping cart management
- ✅ Checkout process
- ✅ Order history
- ✅ State management with Zustand
- ✅ Beautiful animations with Framer Motion

## 📁 Project Structure

```
ecommerce-app/
├── backend/                 # Spring Boot application
│   ├── src/main/java/com/ecommerce/
│   │   ├── config/         # Security, CORS config
│   │   ├── controller/     # REST controllers
│   │   ├── dto/           # Data Transfer Objects
│   │   ├── entity/        # JPA entities
│   │   ├── repository/    # Data repositories
│   │   ├── service/       # Business logic
│   │   ├── security/      # JWT authentication
│   │   └── util/          # Utility classes
│   └── src/main/resources/
│       └── application.yml # Configuration
├── frontend/               # Next.js application
│   ├── app/               # App Router pages
│   ├── components/        # React components
│   ├── store/            # Zustand stores
│   ├── types/            # TypeScript types
│   └── styles/           # Global styles
└── docs/                 # Documentation
```

## 🛠️ Prerequisites

- **Java 17** or higher
- **Node.js 18** or higher
- **PostgreSQL** database
- **Maven** (for backend)
- **npm** or **yarn** (for frontend)

## 🚀 Quick Start

### 1. Clone the Repository
```bash
git clone <repository-url>
cd ecommerce-app
```

### 2. Backend Setup

#### Database Configuration
1. Create a PostgreSQL database named `ecommerce_db`
2. Update `backend/src/main/resources/application.yml` with your database credentials

#### Run Backend
```bash
cd backend
mvn spring-boot:run
```

The backend will start on `http://localhost:8080`

### 3. Frontend Setup

#### Install Dependencies
```bash
cd frontend
npm install
```

#### Run Frontend
```bash
npm run dev
```

The frontend will start on `http://localhost:3000`

## 🔧 Configuration

### Backend Configuration
Update `backend/src/main/resources/application.yml`:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/ecommerce_db
    username: your_username
    password: your_password
  
  security:
    jwt:
      secret: your-super-secret-jwt-key
      expiration: 86400000

stripe:
  secret-key: your_stripe_secret_key
  publishable-key: your_stripe_publishable_key
```

### Frontend Configuration
The frontend is configured to connect to the backend at `http://localhost:8080`. Update API endpoints in components if needed.

## 📚 API Endpoints

### Authentication
- `POST /api/auth/register` - User registration
- `POST /api/auth/login` - User login
- `GET /api/auth/profile` - Get user profile

### Products
- `GET /api/products` - Get all products (paginated)
- `GET /api/products/{id}` - Get product by ID
- `GET /api/products/category/{category}` - Get products by category
- `GET /api/products/search?q={query}` - Search products
- `POST /api/products` - Create product (admin)
- `PUT /api/products/{id}` - Update product (admin)
- `DELETE /api/products/{id}` - Delete product (admin)

## 🎨 UI Components

The frontend uses a combination of:
- **Tailwind CSS** for utility-first styling
- **shadcn/ui** for beautiful, accessible components
- **Framer Motion** for smooth animations
- **Lucide React** for consistent icons

## 🔐 Security Features

- JWT-based authentication
- Password encryption with BCrypt
- CORS configuration
- Input validation
- Role-based access control

## 💳 Payment Integration

The application is prepared for Stripe integration:
- Payment intent creation
- Webhook handling
- Order status management

## 🧪 Testing

### Backend Testing
```bash
cd backend
mvn test
```

### Frontend Testing
```bash
cd frontend
npm run test
```

## 📦 Deployment

### Backend Deployment
1. Build the JAR file: `mvn clean package`
2. Deploy to your preferred cloud platform (AWS, Azure, GCP, etc.)

### Frontend Deployment
1. Build the production bundle: `npm run build`
2. Deploy to Vercel, Netlify, or your preferred hosting platform

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests if applicable
5. Submit a pull request

## 📄 License

This project is licensed under the MIT License.

## 🆘 Support

If you encounter any issues or have questions:
1. Check the documentation in the `docs/` folder
2. Review the API endpoints
3. Check the console logs for errors
4. Open an issue on GitHub

## 🚀 Future Enhancements

- [ ] Admin dashboard
- [ ] Product reviews & ratings
- [ ] Email notifications
- [ ] Advanced search filters
- [ ] Wishlist functionality
- [ ] Multi-language support
- [ ] Mobile app (React Native)
- [ ] Analytics dashboard
- [ ] Inventory management
- [ ] Shipping integration

---

**Happy coding! 🎉**
