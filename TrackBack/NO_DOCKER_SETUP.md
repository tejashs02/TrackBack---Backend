# 🚀 **TrackBack Setup Without Docker - Complete Guide**

## 📋 **What You Need**

Instead of Docker, you'll install these locally:
- **MySQL 8.0+** - For user data, matches, admin data
- **MongoDB** - For items with geospatial search (or we can use H2 as alternative)
- **Java 17+, Maven 3.6+, Eclipse IDE**

## 🗄️ **Database Setup Options**

### **Option 1: MySQL + MongoDB (Full Features)**
- **MySQL**: User data, matches, admin data
- **MongoDB**: Items with geospatial search capabilities

### **Option 2: MySQL Only (Simplified)**
- **MySQL**: All data including items
- Modify item-service to use MySQL instead of MongoDB

### **Option 3: H2 Database (Easiest)**
- **H2**: In-memory database for development
- No installation required, data resets on restart

## 🎯 **Recommended: Option 1 (MySQL + MongoDB)**

### **Step 1: Install MySQL**

**Windows:**
1. Download MySQL Installer from https://dev.mysql.com/downloads/installer/
2. Run installer and select "Developer Default"
3. Set root password (remember this!)
4. Complete installation

**macOS:**
```bash
# Using Homebrew
brew install mysql
brew services start mysql

# Set root password
mysql_secure_installation
```

**Linux (Ubuntu/Debian):**
```bash
sudo apt update
sudo apt install mysql-server
sudo systemctl start mysql
sudo mysql_secure_installation
```

### **Step 2: Install MongoDB**

**Windows:**
1. Download MongoDB Community Server from https://www.mongodb.com/try/download/community
2. Run installer with default settings
3. MongoDB will start automatically as a service

**macOS:**
```bash
# Using Homebrew
brew tap mongodb/brew
brew install mongodb-community
brew services start mongodb-community
```

**Linux (Ubuntu/Debian):**
```bash
# Import MongoDB public key
wget -qO - https://www.mongodb.org/static/pgp/server-6.0.asc | sudo apt-key add -

# Add MongoDB repository
echo "deb [ arch=amd64,arm64 ] https://repo.mongodb.org/apt/ubuntu focal/mongodb-org/6.0 multiverse" | sudo tee /etc/apt/sources.list.d/mongodb-org-6.0.list

# Install MongoDB
sudo apt update
sudo apt install mongodb-org
sudo systemctl start mongod
sudo systemctl enable mongod
```

### **Step 3: Create MySQL Databases**

```bash
# Connect to MySQL
mysql -u root -p

# Run the setup script
source scripts/setup-mysql.sql

# Or manually create:
CREATE DATABASE trackback_users;
CREATE DATABASE trackback_matches;
CREATE DATABASE trackback_admin;

# Create user (optional)
CREATE USER 'trackback'@'localhost' IDENTIFIED BY 'trackback123';
GRANT ALL PRIVILEGES ON trackback_*.* TO 'trackback'@'localhost';
FLUSH PRIVILEGES;
```

### **Step 4: Verify Database Connections**

**Test MySQL:**
```bash
mysql -u root -p -e "SHOW DATABASES;"
```

**Test MongoDB:**
```bash
# Connect to MongoDB
mongo

# Or with newer versions
mongosh

# Show databases
show dbs
```

## 🔧 **Alternative: Simplified MySQL-Only Setup**

If you prefer to avoid MongoDB, I can modify the item-service to use MySQL:

### **Modified Item Entity (MySQL version)**
```java
@Entity
@Table(name = "items")
public class Item {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private Long userId;
    private String type; // LOST or FOUND
    private String title;
    private String description;
    private String category;
    private String location;
    
    // Coordinates stored as separate fields
    private Double latitude;
    private Double longitude;
    
    private LocalDateTime dateLostFound;
    private LocalDateTime dateReported;
    private String status;
    private String contactEmail;
    private String contactPhone;
    private String preferredContact;
    private Double reward;
    
    // Tags stored as JSON string or separate table
    @Column(columnDefinition = "TEXT")
    private String tags; // JSON array as string
    
    private Long organizationId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    // ... getters and setters
}
```

## 🚀 **Eclipse Setup Steps**

### **1. Import Projects**
1. Open Eclipse IDE
2. File → Import → Existing Maven Projects
3. Browse to project root directory
4. Select all 8 Maven projects
5. Click Finish
6. Wait for Maven dependencies (5-10 minutes)

### **2. Update Database Configuration**

Update each service's `application.yml` with your database credentials:

```yaml
# Replace YOUR_MYSQL_PASSWORD with your actual password
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/trackback_users?createDatabaseIfNotExist=true
    username: root
    password: YOUR_MYSQL_PASSWORD
```

### **3. Start Services in Eclipse**

Right-click each project → Run As → Spring Boot App:

1. **eureka-server** (8761) - Service registry
2. **api-gateway** (8080) - API gateway
3. **user-service** (8081) - User management
4. **item-service** (8082) - Item management
5. **match-service** (8084) - Matching engine
6. **notification-service** (8086) - Email notifications
7. **admin-service** (8085) - Admin operations

## 🧪 **Testing Your Setup**

### **1. Check Services**
- Eureka Dashboard: http://localhost:8761
- All services should show as "UP"

### **2. Test API**
```bash
# Register user
curl -X POST http://localhost:8080/api/users/register \
  -H "Content-Type: application/json" \
  -d '{"name":"Test User","email":"test@example.com","password":"password123","role":"user"}'

# Login
curl -X POST http://localhost:8080/api/users/login \
  -H "Content-Type: application/json" \
  -d '{"email":"test@example.com","password":"password123"}'
```

## 🔗 **Connect to Frontend**

Your React frontend automatically connects to the backend:
- Frontend: http://localhost:3000
- Backend: http://localhost:8080

Start frontend:
```bash
npm run dev
```

## 🎯 **Which Option Should You Choose?**

**For Full Features**: MySQL + MongoDB (Option 1)
- ✅ Geospatial search for items
- ✅ Better performance for item queries
- ✅ All advanced features work

**For Simplicity**: MySQL Only (Option 2)
- ✅ Single database to manage
- ✅ Easier setup and maintenance
- ❌ No geospatial search features

**For Quick Testing**: H2 Database (Option 3)
- ✅ No installation required
- ✅ Perfect for development
- ❌ Data doesn't persist between restarts

## 📞 **Need Help?**

If you encounter any issues:
1. Check if MySQL/MongoDB services are running
2. Verify database credentials in application.yml files
3. Ensure all Maven dependencies are downloaded
4. Check Eclipse console for error messages

**Your TrackBack backend will be fully functional without Docker!** 🚀