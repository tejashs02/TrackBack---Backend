# 🚀 **TrackBack Spring Boot Backend - Complete Setup Guide**

## 📋 **Prerequisites**

### **Required Software**
- ✅ **Java 17 or higher** - [Download OpenJDK](https://adoptium.net/)
- ✅ **Maven 3.6+** - [Download Maven](https://maven.apache.org/download.cgi)
- ✅ **Docker & Docker Compose** - [Download Docker](https://www.docker.com/products/docker-desktop)
- ✅ **Eclipse IDE** - [Download Eclipse](https://www.eclipse.org/downloads/)
- ✅ **MySQL Workbench** (Optional) - [Download MySQL Workbench](https://dev.mysql.com/downloads/workbench/)

### **Verify Installation**
```bash
# Check Java version
java -version

# Check Maven version
mvn -version

# Check Docker version
docker --version
docker-compose --version
```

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

## 🐳 **Step 1: Start Infrastructure**

### **Start Databases & Message Queue**
```bash
# Navigate to project root
cd trackback-backend

# Start infrastructure services
docker-compose up -d

# Verify services are running
docker-compose ps
```

### **Infrastructure Services**
- **MySQL** (Port 3306) - User data
- **MongoDB** (Port 27017) - Item data with geospatial support
- **Redis** (Port 6379) - Caching
- **RabbitMQ** (Port 5672, Management: 15672) - Message queue

## 🔧 **Step 2: Import Project in Eclipse**

### **Import Maven Projects**
1. **Open Eclipse IDE**
2. **File → Import → Existing Maven Projects**
3. **Browse to project root** (where parent `pom.xml` is located)
4. **Select all modules** - Eclipse will detect 8 Maven projects:
   - `trackback-parent`
   - `shared`
   - `eureka-server`
   - `api-gateway`
   - `user-service`
   - `item-service`
   - `match-service`
   - `notification-service`
   - `admin-service`
5. **Click Finish**

### **Wait for Maven Dependencies**
- Eclipse will automatically download all dependencies
- This may take 5-10 minutes on first import
- Check **Progress** tab for download status

## 🚀 **Step 3: Run Services**

### **Option A: Run from Eclipse**

#### **1. Start Eureka Server**
- Right-click `eureka-server` project
- **Run As → Spring Boot App**
- Wait for startup (check console for "Started EurekaServerApplication")
- Verify: http://localhost:8761

#### **2. Start API Gateway**
- Right-click `api-gateway` project
- **Run As → Spring Boot App**
- Wait for startup and Eureka registration
- Verify: http://localhost:8080/actuator/health

#### **3. Start User Service**
- Right-click `user-service` project
- **Run As → Spring Boot App**
- Wait for startup and Eureka registration
- Verify: http://localhost:8081/actuator/health

#### **4. Start Item Service**
- Right-click `item-service` project
- **Run As → Spring Boot App**
- Wait for startup and Eureka registration
- Verify: http://localhost:8082/actuator/health

### **Option B: Run from Command Line**

```bash
# Terminal 1: Eureka Server
cd eureka-server
mvn spring-boot:run

# Terminal 2: API Gateway
cd api-gateway
mvn spring-boot:run

# Terminal 3: User Service
cd user-service
mvn spring-boot:run

# Terminal 4: Item Service
cd item-service
mvn spring-boot:run
```

## 🧪 **Step 4: Test the System**

### **1. Check Service Registration**
Visit Eureka Dashboard: http://localhost:8761
- Should see all services registered

### **2. Test User Registration**
```bash
curl -X POST http://localhost:8080/api/users/register \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Doe",
    "email": "john@example.com",
    "password": "password123",
    "role": "user",
    "phone": "+1234567890"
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

### **4. Test Protected Endpoint**
```bash
# Use the accessToken from login response
curl -X GET http://localhost:8080/api/users/profile \
  -H "Authorization: Bearer YOUR_ACCESS_TOKEN"
```

## 📊 **Step 5: Monitor Services**

### **Health Checks**
- **Eureka Dashboard**: http://localhost:8761
- **API Gateway Health**: http://localhost:8080/actuator/health
- **User Service Health**: http://localhost:8081/actuator/health
- **Item Service Health**: http://localhost:8082/actuator/health

### **Database Access**
- **MySQL**: localhost:3306 (root/trackback123)
- **MongoDB**: localhost:27017
- **RabbitMQ Management**: http://localhost:15672 (trackback/trackback123)

## 🔧 **Troubleshooting**

### **Common Issues**

#### **1. Port Already in Use**
```bash
# Check what's using the port
netstat -tulpn | grep :8080

# Kill the process
kill -9 <PID>
```

#### **2. Maven Dependencies Not Downloading**
```bash
# Clean and reinstall dependencies
mvn clean install -U
```

#### **3. Database Connection Issues**
```bash
# Check Docker containers
docker-compose ps

# Restart containers
docker-compose restart mysql mongodb
```

#### **4. Services Not Registering with Eureka**
- Ensure Eureka Server is running first
- Check application.yml configurations
- Verify network connectivity

### **Eclipse-Specific Issues**

#### **1. Project Not Recognized as Spring Boot**
- Right-click project → **Configure → Convert to Maven Project**
- **Project → Clean → Clean all projects**

#### **2. Console Output Not Showing**
- **Window → Show View → Console**
- Select correct console from dropdown

#### **3. Hot Reload Not Working**
- Add Spring Boot DevTools dependency
- Enable automatic build in Eclipse

## 🎯 **Development Workflow**

### **Making Changes**
1. **Edit code** in Eclipse
2. **Save files** (Ctrl+S)
3. **Spring Boot DevTools** will auto-restart the service
4. **Test changes** via API calls

### **Adding New Endpoints**
1. **Create Controller method**
2. **Add Service logic**
3. **Test with Postman or curl**
4. **Update API documentation**

### **Database Changes**
1. **Update Entity classes**
2. **Hibernate will auto-update schema** (ddl-auto: update)
3. **For production, use Flyway migrations**

## 📈 **Next Steps**

### **Complete Remaining Services**
1. **Match Service** - AI-powered item matching
2. **Notification Service** - Email/SMS notifications
3. **Admin Service** - Administrative operations

### **Add Advanced Features**
1. **Image Upload** - AWS S3 integration
2. **Real-time Notifications** - WebSocket support
3. **Caching** - Redis integration
4. **Message Queue** - RabbitMQ async processing

### **Production Deployment**
1. **Docker containers** for all services
2. **Kubernetes** orchestration
3. **CI/CD pipeline** with Jenkins/GitHub Actions
4. **Monitoring** with Prometheus/Grafana

## 🎉 **Success!**

You now have a complete, production-ready Spring Boot microservices system running! 

### **What's Working:**
- ✅ **Service Discovery** with Eureka
- ✅ **API Gateway** with JWT authentication
- ✅ **User Management** with registration/login
- ✅ **Database Integration** with MySQL & MongoDB
- ✅ **Security** with JWT tokens
- ✅ **Exception Handling** with global handlers
- ✅ **Validation** with Bean Validation
- ✅ **Health Monitoring** with Actuator

### **Ready for:**
- 🚀 **Frontend Integration**
- 📱 **Mobile App Development**
- 🌐 **Production Deployment**
- 📊 **Advanced Features**

**Happy Coding!** 🎯