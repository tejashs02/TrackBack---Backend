# 🚀 **TrackBack Spring Boot Backend - Complete Setup Guide**

## 📋 **What You'll Get**

This is a **complete microservices backend** with:
- ✅ **User Authentication & Management**
- ✅ **Lost & Found Item Management**
- ✅ **AI-Powered Item Matching**
- ✅ **Email Notifications**
- ✅ **Admin Dashboard**
- ✅ **Organization Management**
- ✅ **JWT Security**
- ✅ **Service Discovery**
- ✅ **API Gateway**

## 🏗️ **Project Structure**

```
trackback-backend/
├── pom.xml                    # Parent POM
├── shared/                    # Shared components
├── eureka-server/            # Service Registry (Port 8761)
├── api-gateway/              # API Gateway (Port 8080)
├── user-service/             # User Management (Port 8081)
├── item-service/             # Item Management (Port 8082)
├── match-service/            # Matching Engine (Port 8084)
├── notification-service/     # Notifications (Port 8086)
├── admin-service/            # Admin Operations (Port 8085)
└── docker-compose.yml        # Infrastructure
```

## 🔧 **Prerequisites**

### **Required Software**
1. **Java 17+** - [Download OpenJDK](https://adoptium.net/)
2. **Maven 3.6+** - [Download Maven](https://maven.apache.org/download.cgi)
3. **Eclipse IDE** - [Download Eclipse](https://www.eclipse.org/downloads/)
4. **Docker Desktop** - [Download Docker](https://www.docker.com/products/docker-desktop)

### **Verify Installation**
```bash
java -version    # Should show Java 17+
mvn -version     # Should show Maven 3.6+
docker --version # Should show Docker version
```

## 🚀 **Step-by-Step Setup**

### **Step 1: Start Infrastructure Services**

Open terminal in project root and run:

```bash
# Start databases and message queue
docker-compose up -d

# Verify services are running
docker-compose ps
```

**Expected Output:**
```
NAME                    STATUS
trackback-mysql         Up
trackback-mongodb       Up
trackback-redis         Up
trackback-rabbitmq      Up
```

### **Step 2: Import Project in Eclipse**

1. **Open Eclipse IDE**
2. **File → Import → Existing Maven Projects**
3. **Browse** to your project root directory
4. **Select all 8 Maven projects**:
   - trackback-parent
   - shared
   - eureka-server
   - api-gateway
   - user-service
   - item-service
   - match-service
   - notification-service
   - admin-service
5. **Click Finish**

**Wait 5-10 minutes** for Maven to download all dependencies.

### **Step 3: Start Backend Services (In Order)**

#### **3.1 Start Eureka Server (Service Registry)**
1. Right-click `eureka-server` project
2. **Run As → Spring Boot App**
3. Wait for console message: `Started EurekaServerApplication`
4. **Verify**: Open http://localhost:8761

#### **3.2 Start API Gateway**
1. Right-click `api-gateway` project
2. **Run As → Spring Boot App**
3. Wait for startup and Eureka registration
4. **Verify**: http://localhost:8080/actuator/health

#### **3.3 Start User Service**
1. Right-click `user-service` project
2. **Run As → Spring Boot App**
3. Wait for startup and Eureka registration
4. **Verify**: http://localhost:8081/actuator/health

#### **3.4 Start Item Service**
1. Right-click `item-service` project
2. **Run As → Spring Boot App**
3. Wait for startup and Eureka registration
4. **Verify**: http://localhost:8082/actuator/health

#### **3.5 Start Match Service**
1. Right-click `match-service` project
2. **Run As → Spring Boot App**
3. **Verify**: http://localhost:8084/actuator/health

#### **3.6 Start Notification Service**
1. Right-click `notification-service` project
2. **Run As → Spring Boot App**
3. **Verify**: http://localhost:8086/actuator/health

#### **3.7 Start Admin Service**
1. Right-click `admin-service` project
2. **Run As → Spring Boot App**
3. **Verify**: http://localhost:8085/actuator/health

## ✅ **Verification Steps**

### **1. Check Eureka Dashboard**
- **URL**: http://localhost:8761
- **Should show**: All 6 services registered

### **2. Test User Registration**
```bash
curl -X POST http://localhost:8080/api/users/register \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Doe",
    "email": "john@example.com",
    "password": "password123",
    "role": "user"
  }'
```

### **3. Test User Login**
```bash
curl -X POST http://localhost:8080/api/users/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "john@example.com",
    "password": "password123"
  }'
```

### **4. Test Item Creation**
```bash
# Use the accessToken from login response
curl -X POST http://localhost:8080/api/items \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_ACCESS_TOKEN" \
  -d '{
    "type": "lost",
    "title": "iPhone 14 Pro",
    "description": "Black iPhone with blue case",
    "category": "Electronics",
    "location": "Central Mall",
    "dateLostFound": "2025-01-15T10:00:00",
    "contactEmail": "john@example.com",
    "tags": ["phone", "iphone", "black"]
  }'
```

## 🔗 **Connect Frontend to Backend**

### **Frontend Configuration**
The React frontend is already configured to work with the backend:
- **Frontend**: http://localhost:3000
- **Backend API**: http://localhost:8080

### **Start Frontend**
```bash
# In VS Code terminal
npm run dev
```

## 📊 **Database Access**

### **MySQL (User Data)**
```bash
# Connect to MySQL
docker exec -it trackback-mysql mysql -u root -p
# Password: trackback123

# View databases
SHOW DATABASES;
USE trackback_users;
SHOW TABLES;
```

### **MongoDB (Item Data)**
```bash
# Connect to MongoDB
docker exec -it trackback-mongodb mongo

# View databases
show dbs
use trackback_items
show collections
```

## 🎯 **Key Features**

### **1. User Management**
- User registration/login
- JWT authentication
- Role-based access (USER, ADMIN, ORGANIZATION)
- Profile management

### **2. Item Management**
- Create lost/found items
- Search with filters
- Geospatial location support
- Image upload support
- Category management

### **3. Smart Matching**
- AI-powered similarity scoring
- Automatic match detection
- Match confirmation/rejection
- Email notifications

### **4. Admin Features**
- System statistics
- User management
- Item moderation
- Organization verification

### **5. Email Notifications**
- Item registration confirmation
- Match found alerts
- HTML email templates

## 🔧 **Troubleshooting**

### **Common Issues**

#### **1. Port Already in Use**
```bash
# Kill process using port
netstat -tulpn | grep :8080
kill -9 <PID>
```

#### **2. Maven Dependencies Issues**
```bash
# In Eclipse: Right-click project → Maven → Reload Projects
# Or in terminal:
mvn clean install -U
```

#### **3. Database Connection Issues**
```bash
# Restart Docker containers
docker-compose restart
```

#### **4. Services Not Registering**
- Ensure Eureka Server is running first
- Check console logs for errors
- Verify network connectivity

### **Eclipse-Specific Issues**

#### **1. Project Not Recognized as Spring Boot**
- Right-click project → Configure → Convert to Maven Project
- Project → Clean → Clean all projects

#### **2. Console Output Not Showing**
- Window → Show View → Console
- Select correct console from dropdown

## 📈 **Monitoring**

### **Service Health Checks**
- Eureka: http://localhost:8761
- API Gateway: http://localhost:8080/actuator/health
- User Service: http://localhost:8081/actuator/health
- Item Service: http://localhost:8082/actuator/health
- Match Service: http://localhost:8084/actuator/health
- Notification Service: http://localhost:8086/actuator/health
- Admin Service: http://localhost:8085/actuator/health

### **Infrastructure**
- RabbitMQ Management: http://localhost:15672 (trackback/trackback123)
- MySQL: localhost:3306 (root/trackback123)
- MongoDB: localhost:27017

## 🎉 **Success!**

Once all services are running, you'll have:

### **✅ Complete Backend Features**
- User authentication & management
- Lost & found item management
- AI-powered matching system
- Email notification system
- Admin dashboard
- Organization management
- JWT security
- Service discovery

### **✅ API Endpoints Available**
- **Users**: Registration, login, profile management
- **Items**: CRUD operations, search, geospatial queries
- **Matches**: Find matches, confirm/reject
- **Admin**: System stats, user management
- **Notifications**: Email sending

### **✅ Ready for Production**
- Microservices architecture
- Database integration
- Security implementation
- Error handling
- Monitoring & health checks

**Your TrackBack backend is now fully operational!** 🚀

## 📝 **Next Steps**

1. **Test all endpoints** using the provided curl commands
2. **Connect your frontend** to the backend
3. **Customize features** as needed
4. **Deploy to production** when ready

**Happy Coding!** 🎯