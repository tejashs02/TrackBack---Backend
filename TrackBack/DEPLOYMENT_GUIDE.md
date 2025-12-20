# TrackBack - Complete Deployment Guide

## 🎯 **Complete System Overview**

TrackBack now includes **ALL microservices** with advanced features:

### ✅ **Implemented Services**
1. **Eureka Server** (8761) - Service Discovery
2. **API Gateway** (8080) - Routing, Authentication, CORS
3. **User Service** (8081) - Authentication & User Management
4. **Item Service** (8082) - Lost/Found Items with Geospatial Search
5. **Match Service** (8084) - AI-Powered Item Matching
6. **Notification Service** (8086) - Email Notifications
7. **Admin Service** (8085) - System Administration

### 🔥 **Advanced Features**
- **Smart Matching Algorithm** - Multi-factor similarity scoring
- **Email Notifications** - HTML templates with Thymeleaf
- **Geospatial Search** - MongoDB location-based queries
- **Admin Dashboard** - Complete system management
- **Organization Management** - Verification system
- **Real-time Statistics** - System analytics

## 🚀 **Quick Start (Automated)**

### **Option 1: One-Command Startup**
```bash
# Make scripts executable and start everything
chmod +x scripts/*.sh
./scripts/start-all-services.sh
```

### **Option 2: Manual Startup**
```bash
# 1. Start infrastructure
docker-compose up -d

# 2. Start services (in separate terminals)
cd eureka-server && mvn spring-boot:run
cd api-gateway && mvn spring-boot:run  
cd user-service && mvn spring-boot:run
cd item-service && mvn spring-boot:run
cd match-service && mvn spring-boot:run
cd notification-service && mvn spring-boot:run
cd admin-service && mvn spring-boot:run
```

## 🔧 **Service Configuration**

### **Database Setup**
- **MySQL**: Users, Matches, Organizations, Admin data
- **MongoDB**: Items with geospatial indexing
- **Redis**: Caching (ready for future use)
- **RabbitMQ**: Message queue (ready for async processing)

### **Email Configuration**
Update `notification-service/src/main/resources/application.yml`:
```yaml
spring:
  mail:
    host: smtp.gmail.com
    username: your-email@gmail.com
    password: your-app-password
```

## 🧪 **Testing the Complete System**

### **1. User Registration & Authentication**
```bash
# Register user
curl -X POST http://localhost:8080/api/users/register \
  -H "Content-Type: application/json" \
  -d '{"name":"John Doe","email":"john@example.com","password":"password123","role":"user"}'

# Login and get token
curl -X POST http://localhost:8080/api/users/login \
  -H "Content-Type: application/json" \
  -d '{"email":"john@example.com","password":"password123"}'
```

### **2. Item Management**
```bash
# Create lost item
curl -X POST http://localhost:8080/api/items \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -d '{
    "type":"lost",
    "title":"iPhone 14 Pro",
    "description":"Black iPhone with blue case",
    "category":"Electronics",
    "location":"Central Mall Food Court",
    "dateLostFound":"2025-01-15T14:30:00",
    "contactEmail":"john@example.com",
    "tags":["phone","iphone","black","blue"]
  }'

# Search items
curl "http://localhost:8080/api/items/search?q=iphone&type=found"
```

### **3. Smart Matching**
```bash
# Find matches for an item
curl -X POST http://localhost:8080/api/matches/find/ITEM_ID \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"

# Get user matches
curl http://localhost:8080/api/matches/user \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

### **4. Admin Operations**
```bash
# Get system statistics
curl http://localhost:8080/api/admin/stats \
  -H "Authorization: Bearer ADMIN_JWT_TOKEN"

# Get all users (admin only)
curl http://localhost:8080/api/admin/users \
  -H "Authorization: Bearer ADMIN_JWT_TOKEN"
```

## 📊 **Monitoring & Health Checks**

### **Service Health**
- Eureka Dashboard: http://localhost:8761
- API Gateway Health: http://localhost:8080/actuator/health
- User Service Health: http://localhost:8081/actuator/health
- Item Service Health: http://localhost:8082/actuator/health
- Match Service Health: http://localhost:8084/actuator/health
- Notification Service Health: http://localhost:8086/actuator/health
- Admin Service Health: http://localhost:8085/actuator/health

### **Infrastructure**
- RabbitMQ Management: http://localhost:15672 (trackback/trackback123)
- MySQL: localhost:3306 (root/trackback123)
- MongoDB: localhost:27017
- Redis: localhost:6379

## 🎯 **Matching Algorithm Details**

The smart matching system uses weighted scoring:

- **Category Match** (30%) - Exact category matching
- **Location Similarity** (25%) - Common words in location
- **Time Proximity** (20%) - How close in time items were lost/found
- **Description Similarity** (15%) - Common keywords
- **Tag Matching** (10%) - Shared tags

**Threshold**: 60% similarity required for match creation

## 📧 **Email Notification System**

### **Automatic Notifications**
- **Item Registration** - Confirmation email
- **Match Found** - Potential match alerts
- **Match Confirmed** - Contact details shared

### **HTML Templates**
- Professional email design
- Responsive layout
- TrackBack branding
- Call-to-action buttons

## 🔐 **Security Features**

### **JWT Authentication**
- Secure token-based auth
- Role-based access control
- Token validation at gateway

### **API Security**
- CORS configuration
- Input validation
- SQL injection prevention
- XSS protection

## 🌐 **Frontend Integration**

The React frontend automatically integrates with:
- User authentication
- Item management
- Search functionality
- Match notifications
- Admin dashboard

## 🚀 **Production Deployment**

### **Docker Production**
```bash
# Build production images
mvn clean package -DskipTests
docker-compose -f docker-compose.prod.yml build
docker-compose -f docker-compose.prod.yml up -d
```

### **Kubernetes**
```bash
kubectl apply -f k8s/
```

### **Environment Variables**
```bash
# Database
MYSQL_URL=jdbc:mysql://prod-mysql:3306/trackback
MONGODB_URI=mongodb://prod-mongo:27017/trackback

# Email
MAIL_USERNAME=noreply@yourcompany.com
MAIL_PASSWORD=your-smtp-password

# JWT
JWT_SECRET=your-production-secret-key

# Service Discovery
EUREKA_URL=http://eureka-server:8761/eureka/
```

## 🔧 **Troubleshooting**

### **Common Issues**

1. **Services not registering with Eureka**
   ```bash
   # Check Eureka is running
   curl http://localhost:8761/eureka/apps
   ```

2. **Database connection issues**
   ```bash
   # Check Docker containers
   docker-compose ps
   docker-compose logs mysql
   ```

3. **Email not sending**
   ```bash
   # Check SMTP configuration
   curl http://localhost:8086/actuator/health
   ```

4. **Matching not working**
   ```bash
   # Check match service logs
   curl http://localhost:8084/actuator/health
   ```

## 📈 **Performance Optimization**

### **Database Indexing**
- MongoDB geospatial indexes for location search
- MySQL indexes on foreign keys
- Composite indexes for common queries

### **Caching Strategy**
- Redis ready for user sessions
- Application-level caching for frequent queries
- CDN for static assets

### **Load Balancing**
- Eureka client-side load balancing
- API Gateway request distribution
- Database connection pooling

## 🎯 **Next Steps & Enhancements**

1. **Image Upload** - AWS S3 integration
2. **Real-time Chat** - WebSocket messaging
3. **Mobile App** - React Native
4. **ML Image Recognition** - TensorFlow integration
5. **Push Notifications** - Firebase integration
6. **Analytics Dashboard** - Advanced reporting
7. **Multi-language Support** - i18n
8. **Social Login** - OAuth integration

## 📝 **API Documentation**

Complete API documentation available at:
- Swagger UI: http://localhost:8080/swagger-ui.html (when configured)
- Postman Collection: Available in `/docs` folder

---

**🎉 Congratulations!** You now have a complete, production-ready microservices system for lost & found management with advanced matching capabilities, email notifications, and comprehensive admin features!