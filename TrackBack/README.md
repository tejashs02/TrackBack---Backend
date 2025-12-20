# TrackBack - Lost & Found Management System

A comprehensive microservices-based platform for managing lost and found items with intelligent matching capabilities.

## 🏗️ Architecture Overview

TrackBack follows a microservices architecture with the following components:

- **Eureka Server** (Port 8761) - Service Registry
- **API Gateway** (Port 8080) - Request routing and authentication
- **User Service** (Port 8081) - User management and authentication
- **Item Service** (Port 8082) - Lost/Found items management
- **Match Service** (Port 8084) - AI-powered item matching
- **Notification Service** (Port 8086) - Email/SMS notifications
- **Admin Service** (Port 8085) - Administrative operations

## 🚀 Quick Start

### Prerequisites
- Java 17 or higher
- Maven 3.6+
- Docker and Docker Compose
- Node.js 16+ (for frontend)

### 1. Start Infrastructure Services

```bash
# Start databases and message queue
docker-compose up -d
```

This will start:
- MySQL (Port 3306) - User data
- MongoDB (Port 27017) - Item data with geospatial support
- Redis (Port 6379) - Caching
- RabbitMQ (Port 5672, Management: 15672) - Message queue

### 2. Start Backend Services

Start services in this order:

```bash
# 1. Start Eureka Server
cd eureka-server
mvn spring-boot:run

# 2. Start API Gateway (in new terminal)
cd api-gateway
mvn spring-boot:run

# 3. Start User Service (in new terminal)
cd user-service
mvn spring-boot:run

# 4. Start Item Service (in new terminal)
cd item-service
mvn spring-boot:run
```

### 3. Start Frontend

The React frontend is already running at http://localhost:3000

### 4. Verify Setup

- **Eureka Dashboard**: http://localhost:8761
- **API Gateway**: http://localhost:8080
- **Frontend**: http://localhost:3000
- **RabbitMQ Management**: http://localhost:15672 (trackback/trackback123)

## 📊 Database Setup

### MySQL (User Service)
```sql
CREATE DATABASE trackback_users;
-- Tables are auto-created by Hibernate
```

### MongoDB (Item Service)
```javascript
// Database: trackback_items
// Collections are auto-created
// Geospatial indexes are automatically configured
```

## 🔐 Authentication

The system uses JWT-based authentication:

1. **Register/Login** through User Service
2. **JWT Token** is generated and returned
3. **API Gateway** validates tokens for protected routes
4. **User context** is passed to downstream services via headers

### Demo Accounts
- **User**: Any email with password
- **Admin**: Email containing "admin"
- **Organization**: Email containing "org"

## 🛠️ API Endpoints

### User Service (Port 8081)
```
POST /api/users/register - User registration
POST /api/users/login - User authentication
GET /api/users/profile - Get user profile
PUT /api/users/profile - Update user profile
```

### Item Service (Port 8082)
```
POST /api/items - Create new item
GET /api/items/search - Search items with filters
GET /api/items/{id} - Get item details
GET /api/items/user - Get user's items
GET /api/items/nearby - Get nearby items (geospatial)
PUT /api/items/{id} - Update item
DELETE /api/items/{id} - Delete item
```

### API Gateway (Port 8080)
All requests go through the gateway:
```
http://localhost:8080/api/users/* -> User Service
http://localhost:8080/api/items/* -> Item Service
```

## 🔧 Configuration

### Environment Variables
```bash
# Database Configuration
MYSQL_URL=jdbc:mysql://localhost:3306/trackback_users
MYSQL_USERNAME=root
MYSQL_PASSWORD=trackback123

MONGODB_URI=mongodb://localhost:27017/trackback_items

# JWT Configuration
JWT_SECRET=trackback-secret-key-for-jwt-token-generation-and-validation
JWT_EXPIRATION=86400000

# Service Discovery
EUREKA_URL=http://localhost:8761/eureka/
```

## 🧪 Testing

### Manual Testing with curl

```bash
# Register a user
curl -X POST http://localhost:8080/api/users/register \
  -H "Content-Type: application/json" \
  -d '{"name":"John Doe","email":"john@example.com","password":"password123","role":"user"}'

# Login
curl -X POST http://localhost:8080/api/users/login \
  -H "Content-Type: application/json" \
  -d '{"email":"john@example.com","password":"password123"}'

# Create an item (use token from login)
curl -X POST http://localhost:8080/api/items \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -d '{"type":"lost","title":"iPhone 14","description":"Black iPhone with blue case","category":"Electronics","location":"Central Mall","dateLostFound":"2025-01-15T10:00:00"}'
```

## 📈 Monitoring

### Health Checks
- **Eureka**: http://localhost:8761
- **API Gateway**: http://localhost:8080/actuator/health
- **User Service**: http://localhost:8081/actuator/health
- **Item Service**: http://localhost:8082/actuator/health

### Metrics
All services expose metrics at `/actuator/metrics`

## 🔄 Development Workflow

1. **Make changes** to any service
2. **Restart** the specific service
3. **Test** through the API Gateway
4. **Frontend** automatically reflects changes

## 🚀 Production Deployment

### Docker Build
```bash
# Build all services
mvn clean package -DskipTests

# Build Docker images
docker-compose -f docker-compose.prod.yml build

# Deploy
docker-compose -f docker-compose.prod.yml up -d
```

### Kubernetes
```bash
kubectl apply -f k8s/
```

## 🔧 Troubleshooting

### Common Issues

1. **Service not registering with Eureka**
   - Check Eureka server is running
   - Verify network connectivity
   - Check application.yml configuration

2. **Database connection issues**
   - Ensure Docker containers are running
   - Check database credentials
   - Verify database creation

3. **JWT authentication failures**
   - Check JWT secret consistency across services
   - Verify token format and expiration

4. **CORS issues**
   - API Gateway handles CORS for all services
   - Check gateway configuration

### Logs
```bash
# View service logs
docker-compose logs -f mysql
docker-compose logs -f mongodb

# Application logs are in console output
```

## 🎯 Next Steps

1. **Complete remaining services** (Match, Notification, Admin)
2. **Add image upload** functionality
3. **Implement ML-based** item matching
4. **Add real-time notifications** with WebSocket
5. **Deploy to cloud** (AWS/Azure/GCP)

## 📝 License

This project is licensed under the MIT License.