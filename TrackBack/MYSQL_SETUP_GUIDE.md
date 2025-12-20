# 🚀 **TrackBack Spring Boot Backend - MySQL Setup Guide**

## 📋 **Prerequisites**

### **Required Software**
- ✅ **Java 17 or higher** - [Download OpenJDK](https://adoptium.net/)
- ✅ **Maven 3.6+** - [Download Maven](https://maven.apache.org/download.cgi)
- ✅ **Eclipse IDE** - [Download Eclipse](https://www.eclipse.org/downloads/)
- ✅ **MySQL 8.0+** - [Download MySQL](https://dev.mysql.com/downloads/mysql/)
- ✅ **MySQL Workbench** (Optional) - [Download MySQL Workbench](https://dev.mysql.com/downloads/workbench/)

### **Verify Installation**
```bash
# Check Java version
java -version

# Check Maven version
mvn -version

# Check MySQL version
mysql --version
```

## 🗄️ **Step 1: Setup MySQL Database**

### **1.1 Start MySQL Service**

**Windows:**
```cmd
# Start MySQL service
net start mysql80

# Or start from Services panel
services.msc → MySQL80 → Start
```

**macOS:**
```bash
# Start MySQL service
sudo /usr/local/mysql/support-files/mysql.server start

# Or using Homebrew
brew services start mysql
```

**Linux:**
```bash
# Start MySQL service
sudo systemctl start mysql

# Enable auto-start
sudo systemctl enable mysql
```

### **1.2 Create Databases**

**Option A: Using MySQL Command Line**
```bash
# Connect to MySQL
mysql -u root -p

# Create databases
CREATE DATABASE trackback_users;
CREATE DATABASE trackback_matches;
CREATE DATABASE trackback_admin;

# Create user (optional but recommended)
CREATE USER 'trackback'@'localhost' IDENTIFIED BY 'trackback123';
GRANT ALL PRIVILEGES ON trackback_users.* TO 'trackback'@'localhost';
GRANT ALL PRIVILEGES ON trackback_matches.* TO 'trackback'@'localhost';
GRANT ALL PRIVILEGES ON trackback_admin.* TO 'trackback'@'localhost';
FLUSH PRIVILEGES;

# Exit MySQL
EXIT;
```

**Option B: Using MySQL Workbench**
1. Open MySQL Workbench
2. Connect to your MySQL server
3. Execute the SQL commands above

### **1.3 Verify Database Creation**
```sql
SHOW DATABASES;
```
You should see:
- trackback_users
- trackback_matches  
- trackback_admin

## 📦 **Step 2: Setup MongoDB (Alternative to Docker)**

Since items are stored in MongoDB, you have two options:

### **Option A: Install MongoDB Locally**
1. **Download MongoDB**: https://www.mongodb.com/try/download/community
2. **Install and start MongoDB service**
3. **Default connection**: mongodb://localhost:27017

### **Option B: Use MongoDB Atlas (Cloud)**
1. **Sign up**: https://www.mongodb.com/cloud/atlas
2. **Create free cluster**
3. **Get connection string**: mongodb+srv://username:password@cluster.mongodb.net/trackback_items

### **Option C: Use H2 Database (Simplest)**
We can modify the item-service to use H2 instead of MongoDB for simplicity.

## 🔧 **Step 3: Update Application Configuration**

### **3.1 Update User Service Configuration**
```yaml
# user-service/src/main/resources/application.yml
server:
  port: 8081

spring:
  application:
    name: user-service
  datasource:
    url: jdbc:mysql://localhost:3306/trackback_users?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC
    username: root  # or 'trackback' if you created the user
    password: YOUR_MYSQL_PASSWORD  # Replace with your MySQL password
    driver-class-name: com.mysql.cj.jdbc.Driver
  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true
    properties:
      hibernate:
        dialect: org.hibernate.dialect.MySQLDialect

eureka:
  client:
    service-url:
      defaultZone: http://localhost:8761/eureka/
  instance:
    prefer-ip-address: true

jwt:
  secret: trackback-secret-key-for-jwt-token-generation-and-validation-must-be-at-least-256-bits
  expiration: 86400000

management:
  endpoints:
    web:
      exposure:
        include: health,info,metrics
  endpoint:
    health:
      show-details: always

logging:
  level:
    com.trackback: DEBUG
```

### **3.2 Update Item Service Configuration**

**If using MongoDB locally:**
```yaml
# item-service/src/main/resources/application.yml
server:
  port: 8082

spring:
  application:
    name: item-service
  data:
    mongodb:
      uri: mongodb://localhost:27017/trackback_items

eureka:
  client:
    service-url:
      defaultZone: http://localhost:8761/eureka/
  instance:
    prefer-ip-address: true

management:
  endpoints:
    web:
      exposure:
        include: health,info,metrics
  endpoint:
    health:
      show-details: always

logging:
  level:
    com.trackback: DEBUG
```

**If using MongoDB Atlas:**
```yaml
# item-service/src/main/resources/application.yml
spring:
  data:
    mongodb:
      uri: mongodb+srv://username:password@cluster.mongodb.net/trackback_items
```

### **3.3 Update Match Service Configuration**
```yaml
# match-service/src/main/resources/application.yml
server:
  port: 8084

spring:
  application:
    name: match-service
  datasource:
    url: jdbc:mysql://localhost:3306/trackback_matches?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC
    username: root  # or 'trackback'
    password: YOUR_MYSQL_PASSWORD
    driver-class-name: com.mysql.cj.jdbc.Driver
  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true
    properties:
      hibernate:
        dialect: org.hibernate.dialect.MySQLDialect

eureka:
  client:
    service-url:
      defaultZone: http://localhost:8761/eureka/
  instance:
    prefer-ip-address: true

management:
  endpoints:
    web:
      exposure:
        include: health,info,metrics
  endpoint:
    health:
      show-details: always

logging:
  level:
    com.trackback: DEBUG
```

### **3.4 Update Admin Service Configuration**
```yaml
# admin-service/src/main/resources/application.yml
server:
  port: 8085

spring:
  application:
    name: admin-service
  datasource:
    url: jdbc:mysql://localhost:3306/trackback_admin?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC
    username: root  # or 'trackback'
    password: YOUR_MYSQL_PASSWORD
    driver-class-name: com.mysql.cj.jdbc.Driver
  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true
    properties:
      hibernate:
        dialect: org.hibernate.dialect.MySQLDialect

eureka:
  client:
    service-url:
      defaultZone: http://localhost:8761/eureka/
  instance:
    prefer-ip-address: true

management:
  endpoints:
    web:
      exposure:
        include: health,info,metrics
  endpoint:
    health:
      show-details: always

logging:
  level:
    com.trackback: DEBUG
```

### **3.5 Update Notification Service Configuration**
```yaml
# notification-service/src/main/resources/application.yml
server:
  port: 8086

spring:
  application:
    name: notification-service
  mail:
    host: smtp.gmail.com
    port: 587
    username: your-email@gmail.com  # Replace with your email
    password: your-app-password     # Replace with your app password
    properties:
      mail:
        smtp:
          auth: true
          starttls:
            enable: true

eureka:
  client:
    service-url:
      defaultZone: http://localhost:8761/eureka/
  instance:
    prefer-ip-address: true

management:
  endpoints:
    web:
      exposure:
        include: health,info,metrics
  endpoint:
    health:
      show-details: always

logging:
  level:
    com.trackback: DEBUG
```

## 🚀 **Step 4: Start Services in Eclipse**

### **4.1 Import Projects**
1. **Open Eclipse IDE**
2. **File → Import → Existing Maven Projects**
3. **Browse** to your project root directory
4. **Select all Maven projects** (8 projects total)
5. **Click Finish**
6. **Wait** for Maven to download dependencies (5-10 minutes)

### **4.2 Start Services in Order**

**Start each service by right-clicking project → Run As → Spring Boot App**

1. ✅ **eureka-server** (Port 8761)
   - Wait for "Started EurekaServerApplication"
   - Verify: http://localhost:8761

2. ✅ **api-gateway** (Port 8080)
   - Wait for startup and Eureka registration
   - Verify: http://localhost:8080/actuator/health

3. ✅ **user-service** (Port 8081)
   - Wait for startup and Eureka registration
   - Verify: http://localhost:8081/actuator/health

4. ✅ **item-service** (Port 8082)
   - Wait for startup and Eureka registration
   - Verify: http://localhost:8082/actuator/health

5. ✅ **match-service** (Port 8084)
   - Wait for startup
   - Verify: http://localhost:8084/actuator/health

6. ✅ **notification-service** (Port 8086)
   - Wait for startup
   - Verify: http://localhost:8086/actuator/health

7. ✅ **admin-service** (Port 8085)
   - Wait for startup
   - Verify: http://localhost:8085/actuator/health

## 🧪 **Step 5: Test the System**

### **5.1 Check Service Registration**
Visit: http://localhost:8761
- Should show all services registered

### **5.2 Test User Registration**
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

### **5.3 Test User Login**
```bash
curl -X POST http://localhost:8080/api/users/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "john@example.com",
    "password": "password123"
  }'
```

### **5.4 Test Item Creation**
```bash
# Use the accessToken from login response
curl -X POST http://localhost:8080/api/items \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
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

## 🔧 **Troubleshooting**

### **Common MySQL Issues**

#### **1. Connection Refused**
```bash
# Check if MySQL is running
sudo systemctl status mysql  # Linux
brew services list | grep mysql  # macOS

# Start MySQL if not running
sudo systemctl start mysql  # Linux
brew services start mysql  # macOS
```

#### **2. Access Denied**
```sql
# Reset MySQL password if needed
ALTER USER 'root'@'localhost' IDENTIFIED BY 'new_password';
FLUSH PRIVILEGES;
```

#### **3. Database Not Found**
```sql
# Create databases manually
CREATE DATABASE trackback_users;
CREATE DATABASE trackback_matches;
CREATE DATABASE trackback_admin;
```

### **Common Spring Boot Issues**

#### **1. Port Already in Use**
```bash
# Find process using port
netstat -tulpn | grep :8081

# Kill process
kill -9 <PID>
```

#### **2. Maven Dependencies**
```bash
# Clean and reinstall
mvn clean install -U
```

#### **3. Database Connection**
- Check MySQL is running
- Verify username/password in application.yml
- Ensure databases exist

## 📊 **Database Schema**

The applications will automatically create these tables:

### **trackback_users database:**
- users
- organizations (admin service)

### **trackback_matches database:**
- matches

### **trackback_items database (MongoDB):**
- items collection

## 🎯 **Success Indicators**

✅ **All services show "UP" in Eureka dashboard**
✅ **User registration/login works**
✅ **Item creation works**
✅ **Database tables are created automatically**
✅ **Frontend connects to backend successfully**

## 🔗 **Connect to Frontend**

Your React frontend will automatically connect to:
- **Backend API**: http://localhost:8080
- **All endpoints** work through the API Gateway

Start your React frontend with:
```bash
npm run dev
```

**Your complete TrackBack system is now running!** 🚀