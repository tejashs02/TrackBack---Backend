# 🚀 **TrackBack - Single Spring Boot Application Setup Guide**

## 📋 **What You Get**

This is now a **single Spring Boot monolith application** with all features:
- ✅ **User Authentication & Management**
- ✅ **Lost & Found Item Management**
- ✅ **AI-Powered Item Matching**
- ✅ **Admin Dashboard**
- ✅ **Organization Management**
- ✅ **JWT Security**
- ✅ **Email Notifications**

## 🏗️ **Simplified Architecture**

```
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   React Frontend │    │  Spring Boot    │    │     MySQL       │
│   (Port 3000)   │◄──►│   Backend       │◄──►│   Database      │
└─────────────────┘    │   (Port 8080)   │    │   (Port 3306)   │
                       └─────────────────┘    └─────────────────┘
```

## 🔧 **Prerequisites**

### **Required Software**
- ✅ **Java 17+** - [Download OpenJDK](https://adoptium.net/)
- ✅ **Maven 3.6+** - [Download Maven](https://maven.apache.org/download.cgi)
- ✅ **Eclipse IDE** - [Download Eclipse](https://www.eclipse.org/downloads/)
- ✅ **MySQL 8.0+** - [Download MySQL](https://dev.mysql.com/downloads/mysql/)

### **Verify Installation**
```bash
java -version    # Should show Java 17+
mvn -version     # Should show Maven 3.6+
mysql --version  # Should show MySQL 8.0+
```

## 🗄️ **Step 1: Setup MySQL Database**

### **Start MySQL Service**
```bash
# Windows
net start mysql80

# macOS
sudo /usr/local/mysql/support-files/mysql.server start

# Linux
sudo systemctl start mysql
```

### **Create Database**
```bash
# Connect to MySQL
mysql -u root -p

# Create database
CREATE DATABASE trackback;

# Exit MySQL
EXIT;
```

## 🚀 **Step 2: Setup Spring Boot Application**

### **Import Project in Eclipse**
1. **Open Eclipse IDE**
2. **File → Import → Existing Maven Projects**
3. **Browse** to project root directory (where `pom.xml` is located)
4. **Select the project** and click **Finish**
5. **Wait** for Maven to download dependencies (5-10 minutes)

### **Update Database Configuration**
Update `src/main/resources/application.yml`:
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/trackback?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
    username: root
    password: YOUR_MYSQL_PASSWORD  # Replace with your MySQL password
```

## 🎯 **Step 3: Run the Application**

### **In Eclipse**
1. **Right-click** the project
2. **Run As → Spring Boot App**
3. **Wait** for startup (check console for "Started TrackBackApplication")
4. **Verify**: http://localhost:8080/actuator/health

### **From Command Line**
```bash
# Navigate to project directory
cd trackback-backend

# Run the application
mvn spring-boot:run
```

## 🧪 **Step 4: Test the Application**

### **Health Check**
Visit: http://localhost:8080/actuator/health
- Should return: `{"status":"UP"}`

### **Test User Registration**
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Doe",
    "email": "john@example.com",
    "password": "password123",
    "role": "USER"
  }'
```

### **Test User Login**
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "john@example.com",
    "password": "password123"
  }'
```

### **Test Item Creation**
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

## 🔗 **Step 5: Connect Frontend**

### **Update Frontend API Configuration**
The React frontend should now connect to:
- **Backend**: http://localhost:8080

### **Update Frontend Auth Endpoints**
In your React app, update API calls to use:
- **Register**: `POST /api/auth/register`
- **Login**: `POST /api/auth/login`
- **Profile**: `GET /api/users/profile`
- **Items**: `/api/items/*`
- **Matches**: `/api/matches/*`
- **Admin**: `/api/admin/*`

### **Start Frontend**
```bash
# In VS Code terminal
npm run dev
```

## 📊 **API Endpoints**

### **Authentication**
- `POST /api/auth/register` - User registration
- `POST /api/auth/login` - User login
- `POST /api/auth/refresh` - Refresh token

### **Users**
- `GET /api/users/profile` - Get user profile
- `PUT /api/users/profile` - Update user profile
- `GET /api/users/all` - Get all users (Admin only)

### **Items**
- `POST /api/items` - Create item
- `GET /api/items/{id}` - Get item by ID
- `GET /api/items/user` - Get user's items
- `GET /api/items/search` - Search items
- `PUT /api/items/{id}` - Update item
- `DELETE /api/items/{id}` - Delete item

### **Matches**
- `POST /api/matches/find/{itemId}` - Find matches
- `GET /api/matches/user` - Get user matches
- `PUT /api/matches/{id}/confirm` - Confirm match
- `PUT /api/matches/{id}/reject` - Reject match

### **Admin**
- `GET /api/admin/stats` - System statistics
- `GET /api/admin/users` - All users
- `GET /api/admin/items` - All items
- `GET /api/admin/organizations` - All organizations

## 🔧 **Troubleshooting**

### **Common Issues**

#### **1. Port 8080 Already in Use**
```bash
# Find process using port 8080
netstat -tulpn | grep :8080

# Kill the process
kill -9 <PID>
```

#### **2. MySQL Connection Issues**
- Check MySQL is running: `sudo systemctl status mysql`
- Verify credentials in `application.yml`
- Ensure database exists: `SHOW DATABASES;`

#### **3. Maven Dependencies Issues**
```bash
# Clean and reinstall
mvn clean install -U
```

#### **4. Eclipse Issues**
- **Project → Clean → Clean all projects**
- **Right-click project → Maven → Reload Projects**

## 🎯 **Database Schema**

The application will automatically create these tables:
- **users** - User accounts and authentication
- **items** - Lost and found items
- **item_images** - Item image URLs
- **item_tags** - Item tags
- **matches** - Item matches
- **organizations** - Organization data

## 🎉 **Success!**

You now have a **single, simple Spring Boot application** with:

### **✅ Complete Features**
- User authentication with JWT
- Lost & found item management
- AI-powered matching system
- Admin dashboard
- Organization management
- Email notifications (ready to configure)

### **✅ Simple Architecture**
- Single JAR file
- One database (MySQL)
- Easy to deploy and maintain
- No microservices complexity

### **✅ Production Ready**
- Security with JWT
- Input validation
- Error handling
- Database transactions
- Health monitoring

## 🚀 **Next Steps**

1. **Configure Email** - Update SMTP settings in `application.yml`
2. **Add File Upload** - Implement image upload for items
3. **Deploy to Production** - Package as JAR and deploy
4. **Add More Features** - Extend as needed

**Your TrackBack backend is now running as a simple, powerful monolith!** 🎯