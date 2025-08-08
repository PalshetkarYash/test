# 🛒 E-Mart 2025 - Spring Boot E-Commerce Application

A comprehensive e-commerce application built with Spring Boot 3, featuring JWT authentication, PDF generation, email notifications, microservice communication, and containerization.

## 🚀 **Features Implemented**

### ✅ **Core Requirements**
- **Spring Boot 3.5.4** with Java 17
- **REST API** with 9 controllers and full CRUD operations
- **MySQL 8** database with JPA/Hibernate
- **JWT Authentication** (without refresh token)
- **PDF Generation** using iText7
- **Email Service** with HTML templates
- **Logging** with SLF4J and AOP
- **AOP** with @Before and @After aspects
- **Mockito Testing** with comprehensive unit tests
- **Spring Boot Profiles** (dev, prod, test, docker)
- **Docker** containerization with docker-compose
- **Microservice Communication** using RestTemplate
- **JAR Creation** with build scripts

### 🏗️ **Architecture**
```
Controller Layer → Service Layer → Repository Layer → Database
     ↓              ↓                ↓
  REST APIs    Business Logic    Data Access
     ↓              ↓                ↓
  JWT Auth     Email Service    JPA/Hibernate
     ↓              ↓                ↓
  AOP Logging  PDF Generation   MySQL 8
```

## 📋 **API Endpoints**

### 🔐 **Authentication**
- `POST /api/auth/register` - User registration
- `POST /api/auth/login` - User login
- `GET /api/auth/profile` - Get current user's profile
- `PUT /api/auth/profile` - Update current user's profile

### 🏠 **User Addresses**
- `GET /api/users/me/addresses` - Get current user's addresses
- `POST /api/users/me/addresses` - Add address for current user
- `PUT /api/users/me/addresses/{addressId}` - Update current user's address
- `DELETE /api/users/me/addresses/{addressId}` - Delete current user's address

### 🛍️ **Products (Public)**
- `GET /api/products/all` - Get all products
- `GET /api/products/{productId}` - Get product by ID
- `GET /api/products/search?category={name}` - Search products by category name
- `GET /api/products/category/{categoryId}` - Get products by category ID
- `GET /api/products/{productId}/details` - Get all details for a product

### 🗂️ **Categories (Public)**
- `GET /api/categories/parents` - Get parent categories
- `GET /api/categories/{parentName}/children` - Get child categories of a parent
- `GET /api/categories/leaves` - Get all leaf-node categories
- `GET /api/categories/{categoryId}` - Get category by ID

### ⚙️ **Configuration (Public)**
- `GET /api/configs` - Get all configuration types (e.g., 'RAM', 'Storage')
- `GET /api/configs/{configId}` - Get a single configuration type by ID

### 🏠 **Addresses (Admin)**
- `GET /api/addresses/search?city={name}` - Search all user addresses by city **(Admin only)**

### 🛒 **Shopping Cart**
- `GET /api/cart` - Get the current user's cart
- `POST /api/cart/items` - Add an item to the cart
- `PUT /api/cart/items/{productId}` - Update item quantity in cart
- `DELETE /api/cart/items/{productId}` - Remove item from cart
- `POST /api/cart/checkout` - Checkout the cart and create an order

### 📦 **Orders**
- `GET /api/orders` - Get the current user's order history
- `GET /api/orders/{orderId}` - Get a specific order by its ID
- `PATCH /api/orders/{orderId}/status` - Update order status **(Admin only)**

### 📄 **Invoices**
- `GET /api/invoices` - Get the current user's invoices
- `GET /api/invoices/{invoiceId}` - Get a specific invoice by ID
- `GET /api/invoices/{invoiceId}/pdf` - Download an invoice PDF
- `PATCH /api/invoices/{invoiceId}/status` - Update invoice status **(Admin only)**
- `GET /api/invoices/search` - Search invoices by various criteria **(Admin only)**

---

### ⚙️ **Admin Management**

#### **User Management (Admin only)**
- `GET /api/users` - Get all users
- `GET /api/users/{userId}` - Get user by ID
- `GET /api/users/username/{username}` - Get user by username
- `PUT /api/users/{userId}` - Update user
- `DELETE /api/users/{userId}` - Delete user

#### **Product Management (Admin only)**
- `POST /api/products` - Create a new product
- `PUT /api/products/{productId}` - Update a product
- `DELETE /api/products/{productId}` - Delete a product
- `POST /api/products/{productId}/details` - Add a detail to a product
- `PUT /api/products/{productId}/details/{detailId}` - Update a product detail
- `DELETE /api/products/{productId}/details/{detailId}` - Remove a detail from a product

#### **Category Management (Admin only)**
- `POST /api/categories` - Create a new category
- `PUT /api/categories/{ctgMasterId}` - Update a category
- `DELETE /api/categories/{ctgMasterId}` - Delete a category

#### **Configuration Management (Admin only)**
- `POST /api/configs` - Create a new configuration type
- `PUT /api/configs/{configId}` - Update a configuration type
- `DELETE /api/configs/{configId}` - Delete a configuration type

## 🛠️ **Technology Stack**

| Component | Technology | Version |
|-----------|------------|---------|
| **Framework** | Spring Boot | 3.5.4 |
| **Java** | OpenJDK | 17 |
| **Database** | MySQL | 8.0 |
| **ORM** | Hibernate/JPA | 6.x |
| **Security** | Spring Security + JWT | 6.x |
| **PDF** | iText7 | 7.2.5 |
| **Email** | Spring Mail | 3.x |
| **Testing** | JUnit 5 + Mockito | 5.x |
| **Container** | Docker | Latest |
| **Build** | Maven | 3.9.x |

## 🚀 **Quick Start**

### **Prerequisites**
- Java 17 or higher
- Maven 3.6+
- MySQL 8.0+
- Docker (optional)

### **1. Local Development**

```bash
# Clone the repository
git clone <repository-url>
cd E_mart_2025

# Set up MySQL database
mysql -u root -p
CREATE DATABASE emart_2025;

# Run with development profile
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

### **2. Using Build Scripts**

**Windows:**
```cmd
build.bat
```

**Linux/Mac:**
```bash
chmod +x build.sh
./build.sh
```

### **3. Docker Deployment**

```bash
# Build and run with Docker Compose
docker-compose up --build

# Run with development profile (includes MailHog)
docker-compose --profile dev up --build
```

## 📧 **Email Configuration**

### **Development (MailHog)**
- **SMTP Host**: localhost:1025
- **Web UI**: http://localhost:8025
- **No authentication required**

### **Production (Gmail)**
```properties
spring.mail.host=smtp.gmail.com
spring.mail.port=587
spring.mail.username=your-email@gmail.com
spring.mail.password=your-app-password
spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true
```

## 🔧 **Spring Profiles**

### **Development Profile**
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```
- Verbose logging
- H2 console enabled
- MailHog for email testing
- Create-drop database schema

### **Production Profile**
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=prod
```
- Minimal logging
- Environment variables for configuration
- Validate database schema
- Performance optimizations

### **Test Profile**
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=test
```
- H2 in-memory database
- Mock email configuration
- Test-specific settings

### **Docker Profile**
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=docker
```
- Container-optimized settings
- MailHog integration
- Health checks enabled

## 🧪 **Testing**

### **Run All Tests**
```bash
mvn test
```

### **Run Specific Test Class**
```bash
mvn test -Dtest=UserServiceTest
```

### **Run Tests with Coverage**
```bash
mvn test jacoco:report
```

## 📊 **Monitoring & Health Checks**

### **Actuator Endpoints**
- `GET /actuator/health` - Application health
- `GET /actuator/info` - Application information
- `GET /actuator/metrics` - Application metrics

### **Health Check Response**
```json
{
  "status": "UP",
  "components": {
    "db": {
      "status": "UP",
      "details": {
        "database": "MySQL",
        "validationQuery": "isValid()"
      }
    },
    "diskSpace": {
      "status": "UP",
      "details": {
        "total": 499963174912,
        "free": 419430400000,
        "threshold": 10485760
      }
    }
  }
}
```

## 🔐 **JWT Authentication**

### **Token Structure**
```json
{
  "header": {
    "alg": "HS256",
    "typ": "JWT"
  },
  "payload": {
    "sub": "username",
    "iat": 1640995200,
    "exp": 1640997000
  }
}
```

### **Usage**
```bash
# Login to get token
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"testuser","password":"Password123!"}'

# Use token for authenticated requests
curl -X GET http://localhost:8080/api/auth/profile \
  -H "Authorization: Bearer <your-jwt-token>"
```

## 📄 **PDF Generation**

### **Invoice PDF Features**
- Professional invoice layout
- Company branding
- Itemized product list
- Tax calculations
- Total amounts
- Downloadable format

### **Usage**
```bash
# Download invoice PDF
curl -X GET http://localhost:8080/api/invoices/1/pdf \
  -H "Authorization: Bearer <your-jwt-token>" \
  --output invoice-1.pdf
```

## 🔄 **Microservice Communication**

### **Notification Service**
- SMS notifications
- Push notifications
- Email notifications
- Notification history

### **Service URLs**
```properties
notification.service.base-url=http://localhost:8081
sms.service.base-url=http://localhost:8082
push.service.base-url=http://localhost:8083
```

## 🐳 **Docker Commands**

### **Build Image**
```bash
docker build -t emart-2025 .
```

### **Run Container**
```bash
docker run -p 8080:8080 emart-2025
```

### **Docker Compose**
```bash
# Start all services
docker-compose up

# Start with development profile
docker-compose --profile dev up

# Stop all services
docker-compose down

# Remove volumes
docker-compose down -v
```

## 📁 **Project Structure**

```
E_mart_2025/
├── src/
│   ├── main/
│   │   ├── java/com/example/project/
│   │   │   ├── controller/     # REST Controllers
│   │   │   ├── service/        # Business Logic
│   │   │   ├── repository/     # Data Access
│   │   │   ├── model/          # JPA Entities
│   │   │   ├── dto/            # Data Transfer Objects
│   │   │   ├── config/         # Configuration
│   │   │   └── aspect/         # AOP Aspects
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── application-dev.properties
│   │       ├── application-prod.properties
│   │       ├── application-test.properties
│   │       └── application-docker.properties
│   └── test/
│       └── java/com/example/project/
│           └── service/        # Unit Tests
├── target/                     # Build Output
├── Dockerfile                  # Docker Configuration
├── docker-compose.yml          # Docker Compose
├── build.bat                   # Windows Build Script
├── build.sh                    # Linux/Mac Build Script
└── pom.xml                     # Maven Configuration
```

## 🎯 **API Testing**

### **Postman Collection**
Import the following endpoints into Postman:

1. **Authentication**
   - Register User
   - Login User
   - Get Profile

2. **Products**
   - Get All Products
   - Get Product by ID

3. **Orders**
   - Create Order
   - Get User Orders

4. **Invoices**
   - Get Invoice
   - Download PDF

### **cURL Examples**
```bash
# Register user
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "newuser",
    "email": "new@example.com",
    "phoneNo": "1234567890",
    "password": "password123",
    "loyalty": "yes"
  }'

# Get all products
curl -X GET http://localhost:8080/api/products/all

# Checkout cart (requires authentication)
curl -X POST http://localhost:8080/api/cart/checkout \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer <your-jwt-token>" \
  -d '{
    "shippingAddress": "123 Main St, City, State 12345"
  }'

# Get my orders (requires authentication)
curl -X GET http://localhost:8080/api/orders \
  -H "Authorization: Bearer <your-jwt-token>"

```

## 🚨 **Troubleshooting**

### **Common Issues**

1. **Port 8080 already in use**
   ```bash
   # Windows
   netstat -ano | findstr :8080
   taskkill /PID <PID> /F
   
   # Linux/Mac
   lsof -i :8080
   kill -9 <PID>
   ```

2. **Database connection failed**
   - Check MySQL service is running
   - Verify database credentials
   - Ensure database exists

3. **JWT token expired**
   - Tokens expire after 30 minutes
   - Re-login to get new token

4. **Email not sending**
   - Check MailHog is running (dev profile)
   - Verify SMTP configuration (prod profile)

### **Logs**
```bash
# View application logs
tail -f logs/application.log

# View Docker logs
docker-compose logs -f emart-app
```

## 📈 **Performance**

### **Database Optimization**
- Connection pooling with HikariCP
- Batch processing enabled
- Query optimization with indexes

### **Caching**
- JPA second-level cache
- Query result caching
- Static resource caching

### **Monitoring**
- Actuator metrics
- Health checks
- Performance monitoring

## 🔒 **Security**

### **JWT Security**
- HS256 algorithm
- 30-minute expiration
- Secure secret key

### **Database Security**
- Password encryption with BCrypt
- SQL injection prevention
- Input validation

### **API Security**
- CORS configuration
- Request validation
- Error handling

## 📞 **Support**

For issues and questions:
1. Check the troubleshooting section
2. Review application logs
3. Test with provided cURL examples
4. Verify configuration files

## 📄 **License**

This project is licensed under the MIT License - see the LICENSE file for details.

---

**🎉 Happy Coding with E-Mart 2025! 🎉** 