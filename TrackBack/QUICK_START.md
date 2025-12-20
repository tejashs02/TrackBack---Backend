# 🚀 TrackBack Backend - Quick Start Guide

## ⚡ **Super Quick Setup (5 Minutes)**

### **1. Prerequisites Check**
```bash
java -version    # Need Java 17+
mvn -version     # Need Maven 3.6+
docker --version # Need Docker
```

### **2. Start Infrastructure**
```bash
# In project root directory
docker-compose up -d
```

### **3. Import in Eclipse**
1. **File → Import → Existing Maven Projects**
2. **Select project root folder**
3. **Import all 8 Maven projects**
4. **Wait for dependencies to download**

### **4. Start Services in Eclipse (In Order)**

**Start each service by right-clicking project → Run As → Spring Boot App**

1. ✅ **eureka-server** (Port 8761) - Wait for "Started EurekaServerApplication"
2. ✅ **api-gateway** (Port 8080) - Wait for Eureka registration
3. ✅ **user-service** (Port 8081) - Wait for Eureka registration  
4. ✅ **item-service** (Port 8082) - Wait for Eureka registration
5. ✅ **match-service** (Port 8084) - Wait for startup
6. ✅ **notification-service** (Port 8086) - Wait for startup
7. ✅ **admin-service** (Port 8085) - Wait for startup

### **5. Verify Everything Works**

**Check Eureka Dashboard:** http://localhost:8761
- Should show all 6 services registered

**Test API:**
```bash
# Register user
curl -X POST http://localhost:8080/api/users/register \
  -H "Content-Type: application/json" \
  -d '{"name":"John","email":"john@test.com","password":"123456","role":"user"}'

# Login
curl -X POST http://localhost:8080/api/users/login \
  -H "Content-Type: application/json" \
  -d '{"email":"john@test.com","password":"123456"}'
```

## 🎯 **What You Get**

### **✅ Complete Features**
- User registration/login with JWT
- Lost & found item management
- AI-powered item matching
- Email notifications
- Admin dashboard
- Organization management
- Geospatial search
- File upload support

### **✅ All Endpoints Working**
- **Users**: `/api/users/*`
- **Items**: `/api/items/*`
- **Matches**: `/api/matches/*`
- **Admin**: `/api/admin/*`
- **Notifications**: `/api/notifications/*`

### **✅ Databases Ready**
- **MySQL**: User data, matches, admin data
- **MongoDB**: Items with geospatial indexing
- **Redis**: Caching (ready for use)
- **RabbitMQ**: Message queue (ready for async)

## 🔗 **Connect Frontend**

Your React frontend will automatically connect to:
- **Backend API**: http://localhost:8080
- **All endpoints** work through the API Gateway

## 📊 **Monitoring URLs**

- **API Gateway**: http://localhost:8080
- **Eureka Dashboard**: http://localhost:8761  
- **RabbitMQ Management**: http://localhost:15672 (trackback/trackback123)
- **Health Checks**: http://localhost:808X/actuator/health

## 🎉 **You're Done!**

Your complete TrackBack backend is now running with:
- ✅ Microservices architecture
- ✅ Service discovery
- ✅ API Gateway with security
- ✅ Database integration
- ✅ All business features
- ✅ Production-ready code

**Start building your frontend or test the APIs!** 🚀