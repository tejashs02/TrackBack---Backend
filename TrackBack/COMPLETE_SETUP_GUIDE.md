# 🚀 **TrackBack - Complete Setup Guide**

## 📋 **Prerequisites**

### **Required Software**
- ✅ **Node.js 18+** - [Download Node.js](https://nodejs.org/)
- ✅ **VS Code** - [Download VS Code](https://code.visualstudio.com/)
- ✅ **Java 17+** - [Download OpenJDK](https://adoptium.net/)
- ✅ **Maven 3.6+** - [Download Maven](https://maven.apache.org/download.cgi)
- ✅ **Eclipse IDE** - [Download Eclipse](https://www.eclipse.org/downloads/)
- ✅ **Docker & Docker Compose** - [Download Docker](https://www.docker.com/products/docker-desktop)

### **Verify Installation**
```bash
# Check Node.js and npm
node --version
npm --version

# Check Java and Maven
java -version
mvn -version

# Check Docker
docker --version
docker-compose --version
```

---

## 🎨 **PART 1: Frontend Setup (VS Code)**

### **Step 1: Open Project in VS Code**

1. **Open VS Code**
2. **File → Open Folder**
3. **Select the project root directory** (where `package.json` is located)
4. **Trust the workspace** when prompted

### **Step 2: Install VS Code Extensions (Recommended)**

Install these extensions for better development experience:

- **ES7+ React/Redux/React-Native snippets**
- **Prettier - Code formatter**
- **Auto Rename Tag**
- **Bracket Pair Colorizer**
- **GitLens**
- **Thunder Client** (for API testing)

### **Step 3: Install Dependencies**

Open VS Code terminal (`Ctrl+`` ` or `View → Terminal`):

```bash
# Install all dependencies
npm install

# Verify installation
npm list --depth=0
```

### **Step 4: Start Development Server**

```bash
# Start the React development server
npm run dev
```

**Expected Output:**
```
  VITE v5.4.2  ready in 1234 ms

  ➜  Local:   http://localhost:3000/
  ➜  Network: use --host to expose
  ➜  press h + enter to show help
```

### **Step 5: Verify Frontend**

1. **Open browser**: http://localhost:3000
2. **You should see**: TrackBack homepage with navigation
3. **Test navigation**: Click on different menu items

### **Frontend Development Workflow**

```bash
# Development commands
npm run dev          # Start development server
npm run build        # Build for production
npm run preview      # Preview production build
npm run lint         # Run ESLint
```

---

## ☕ **PART 2: Backend Setup (Eclipse IDE)**

### **Step 1: Start Infrastructure Services**

Before starting the backend, start the required databases:

```bash
# Navigate to project root
cd /path/to/your/project

# Start infrastructure (MySQL, MongoDB, Redis, RabbitMQ)
docker-compose up -d

# Verify services are running
docker-compose ps
```

**Expected Services:**
- **MySQL** (Port 3306)
- **MongoDB** (Port 27017)
- **Redis** (Port 6379)
- **RabbitMQ** (Port 5672, Management: 15672)

### **Step 2: Import Backend Projects in Eclipse**

1. **Open Eclipse IDE**
2. **File → Import**
3. **Maven → Existing Maven Projects**
4. **Browse** to your project root directory
5. **Select all Maven projects**:
   - `trackback-parent` (root)
   - `shared`
   - `eureka-server`
   - `api-gateway`
   - `user-service`
   - `item-service`
   - `match-service`
   - `notification-service`
   - `admin-service`
6. **Click Finish**

### **Step 3: Wait for Maven Dependencies**

- Eclipse will download all dependencies automatically
- This may take 5-10 minutes on first import
- Check **Progress** tab for download status
- Look for "Building workspace" to complete

### **Step 4: Configure Eclipse for Spring Boot**

1. **Help → Eclipse Marketplace**
2. **Search for "Spring Tools 4"**
3. **Install Spring Tools 4** (if not already installed)
4. **Restart Eclipse**

### **Step 5: Start Backend Services (In Order)**

#### **5.1 Start Eureka Server (Service Registry)**

1. **Right-click** `eureka-server` project
2. **Run As → Spring Boot App**
3. **Wait for startup** (check console for "Started EurekaServerApplication")
4. **Verify**: Open http://localhost:8761 in browser

#### **5.2 Start API Gateway**

1. **Right-click** `api-gateway` project
2. **Run As → Spring Boot App**
3. **Wait for startup** and Eureka registration
4. **Verify**: http://localhost:8080/actuator/health

#### **5.3 Start User Service**

1. **Right-click** `user-service` project
2. **Run As → Spring Boot App**
3. **Wait for startup** and Eureka registration
4. **Verify**: http://localhost:8081/actuator/health

#### **5.4 Start Item Service**

1. **Right-click** `item-service` project
2. **Run As → Spring Boot App**
3. **Wait for startup** and Eureka registration
4. **Verify**: http://localhost:8082/actuator/health

### **Step 6: Verify Backend Services**

#### **Check Eureka Dashboard**
- **URL**: http://localhost:8761
- **Should show**: All registered services

#### **Test API Endpoints**

**Register a User:**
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

**Login:**
```bash
curl -X POST http://localhost:8080/api/users/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "john@example.com",
    "password": "password123"
  }'
```

---

## 🔗 **PART 3: Connect Frontend to Backend**

### **Step 1: Update Frontend API Configuration**

The frontend is already configured to work with the backend. The API calls go through:
- **Frontend**: http://localhost:3000
- **Backend API Gateway**: http://localhost:8080

### **Step 2: Test Full Stack Integration**

1. **Open Frontend**: http://localhost:3000
2. **Click "Sign Up"** and create an account
3. **Login** with your credentials
4. **Navigate to Dashboard** to see your profile

---

## 🛠️ **Development Workflow**

### **Frontend Development (VS Code)**

```bash
# Start development server
npm run dev

# Make changes to React components
# Hot reload will automatically update the browser
```

**Key Files to Edit:**
- `src/pages/` - Page components
- `src/components/` - Reusable components
- `src/hooks/` - Custom hooks
- `src/types/` - TypeScript types

### **Backend Development (Eclipse)**

1. **Edit Java files** in Eclipse
2. **Save changes** (Ctrl+S)
3. **Spring Boot DevTools** will auto-restart services
4. **Test changes** via frontend or API calls

**Key Packages:**
- `controller/` - REST endpoints
- `service/` - Business logic
- `entity/` - Database models
- `repository/` - Data access

---

## 📊 **Monitoring & Debugging**

### **Frontend Debugging (VS Code)**

1. **Open Developer Tools** in browser (F12)
2. **Console tab** - View JavaScript errors
3. **Network tab** - Monitor API calls
4. **VS Code Debug Console** - Server-side debugging

### **Backend Debugging (Eclipse)**

1. **Console View** - View application logs
2. **Debug Perspective** - Set breakpoints
3. **Variables View** - Inspect variable values
4. **Eureka Dashboard** - Monitor service health

### **Database Access**

**MySQL:**
```bash
# Connect to MySQL
docker exec -it trackback-mysql mysql -u root -p
# Password: trackback123

# Show databases
SHOW DATABASES;
USE trackback_users;
SHOW TABLES;
```

**MongoDB:**
```bash
# Connect to MongoDB
docker exec -it trackback-mongodb mongo

# Show databases
show dbs
use trackback_items
show collections
```

---

## 🔧 **Troubleshooting**

### **Frontend Issues**

#### **Port 3000 Already in Use**
```bash
# Kill process using port 3000
npx kill-port 3000

# Or use different port
npm run dev -- --port 3001
```

#### **Dependencies Not Installing**
```bash
# Clear npm cache
npm cache clean --force

# Delete node_modules and reinstall
rm -rf node_modules package-lock.json
npm install
```

### **Backend Issues**

#### **Port Already in Use**
```bash
# Check what's using the port
netstat -tulpn | grep :8080

# Kill the process
kill -9 <PID>
```

#### **Maven Dependencies Issues**
```bash
# Clean and reinstall
mvn clean install -U
```

#### **Database Connection Issues**
```bash
# Restart Docker containers
docker-compose restart

# Check container logs
docker-compose logs mysql
docker-compose logs mongodb
```

### **Eclipse-Specific Issues**

#### **Project Not Recognized as Spring Boot**
1. **Right-click project** → **Configure** → **Convert to Maven Project**
2. **Project** → **Clean** → **Clean all projects**
3. **Refresh projects** (F5)

#### **Console Output Not Showing**
1. **Window** → **Show View** → **Console**
2. **Select correct console** from dropdown

---

## 🎯 **Quick Start Summary**

### **Terminal 1: Infrastructure**
```bash
docker-compose up -d
```

### **Terminal 2: Frontend (VS Code)**
```bash
npm run dev
```

### **Eclipse: Backend Services**
1. Start `eureka-server`
2. Start `api-gateway`
3. Start `user-service`
4. Start `item-service`

### **Access Points**
- **Frontend**: http://localhost:3000
- **Backend API**: http://localhost:8080
- **Eureka Dashboard**: http://localhost:8761
- **RabbitMQ Management**: http://localhost:15672

---

## 🎉 **Success!**

You now have both frontend and backend running:

### **Frontend (VS Code)**
- ✅ React app with Vite
- ✅ TypeScript support
- ✅ Tailwind CSS styling
- ✅ Hot reload enabled

### **Backend (Eclipse)**
- ✅ Spring Boot microservices
- ✅ Service discovery with Eureka
- ✅ API Gateway with JWT auth
- ✅ Database integration
- ✅ Auto-restart with DevTools

**Happy Coding!** 🚀