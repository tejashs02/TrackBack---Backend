#!/bin/bash

echo "🚀 Starting TrackBack Backend with MySQL..."

# Colors for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m' # No Color

# Function to check if MySQL is running
check_mysql() {
    if command -v mysql &> /dev/null; then
        if mysql -u root -p -e "SELECT 1;" &> /dev/null; then
            echo -e "${GREEN}✅ MySQL is running${NC}"
            return 0
        else
            echo -e "${RED}❌ MySQL is not accessible. Please check your MySQL installation and credentials.${NC}"
            return 1
        fi
    else
        echo -e "${RED}❌ MySQL is not installed. Please install MySQL first.${NC}"
        return 1
    fi
}

# Function to check if databases exist
check_databases() {
    echo -e "${BLUE}📊 Checking databases...${NC}"
    
    databases=("trackback_users" "trackback_matches" "trackback_admin")
    
    for db in "${databases[@]}"; do
        if mysql -u root -p -e "USE $db;" &> /dev/null; then
            echo -e "${GREEN}✅ Database $db exists${NC}"
        else
            echo -e "${YELLOW}⚠️  Database $db does not exist. It will be created automatically.${NC}"
        fi
    done
}

# Function to start a service
start_service() {
    local service_name=$1
    local port=$2
    
    echo -e "${BLUE}Starting $service_name on port $port...${NC}"
    echo "Please start this service in Eclipse:"
    echo "  1. Right-click '$service_name' project"
    echo "  2. Run As → Spring Boot App"
    echo "  3. Wait for startup message"
    echo "  4. Verify: http://localhost:$port/actuator/health"
    echo ""
}

echo -e "${YELLOW}"
echo "=================================================="
echo "TRACKBACK BACKEND STARTUP WITH MYSQL"
echo "=================================================="
echo -e "${NC}"

# Check MySQL
if ! check_mysql; then
    echo -e "${RED}Please install and start MySQL first, then run this script again.${NC}"
    exit 1
fi

# Check databases
check_databases

echo -e "${YELLOW}"
echo "=================================================="
echo "ECLIPSE STARTUP INSTRUCTIONS"
echo "=================================================="
echo -e "${NC}"

echo -e "${BLUE}1. Import Projects in Eclipse:${NC}"
echo "   - File → Import → Existing Maven Projects"
echo "   - Browse to project root directory"
echo "   - Select all 8 Maven projects"
echo "   - Click Finish"
echo "   - Wait for Maven dependencies (5-10 minutes)"
echo ""

echo -e "${BLUE}2. Update Database Passwords:${NC}"
echo "   - Update application.yml files with your MySQL password"
echo "   - Replace 'YOUR_MYSQL_PASSWORD' with your actual password"
echo ""

echo -e "${BLUE}3. Start Services in Eclipse (in this order):${NC}"
echo ""

start_service "eureka-server" "8761"
start_service "api-gateway" "8080"
start_service "user-service" "8081"
start_service "item-service" "8082"
start_service "match-service" "8084"
start_service "notification-service" "8086"
start_service "admin-service" "8085"

echo -e "${YELLOW}"
echo "=================================================="
echo "VERIFICATION URLS"
echo "=================================================="
echo -e "${NC}"
echo "🌐 Eureka Dashboard: http://localhost:8761"
echo "🔗 API Gateway: http://localhost:8080"
echo "👤 User Service: http://localhost:8081/actuator/health"
echo "📦 Item Service: http://localhost:8082/actuator/health"
echo "🔍 Match Service: http://localhost:8084/actuator/health"
echo "📧 Notification Service: http://localhost:8086/actuator/health"
echo "⚙️  Admin Service: http://localhost:8085/actuator/health"
echo ""

echo -e "${YELLOW}"
echo "=================================================="
echo "TEST COMMANDS"
echo "=================================================="
echo -e "${NC}"
echo "# Test user registration:"
echo "curl -X POST http://localhost:8080/api/users/register \\"
echo "  -H \"Content-Type: application/json\" \\"
echo "  -d '{\"name\":\"John Doe\",\"email\":\"john@test.com\",\"password\":\"123456\",\"role\":\"user\"}'"
echo ""
echo "# Test user login:"
echo "curl -X POST http://localhost:8080/api/users/login \\"
echo "  -H \"Content-Type: application/json\" \\"
echo "  -d '{\"email\":\"john@test.com\",\"password\":\"123456\"}'"
echo ""

echo -e "${GREEN}"
echo "=================================================="
echo "MYSQL SETUP COMPLETE!"
echo "=================================================="
echo -e "${NC}"
echo "✅ MySQL is running and accessible"
echo "✅ Databases will be created automatically"
echo "✅ Ready to start Spring Boot services in Eclipse"
echo ""
echo -e "${BLUE}Next: Start the services in Eclipse as instructed above${NC}"
echo -e "${BLUE}Then: Start your React frontend with 'npm run dev'${NC}"
echo ""
echo -e "${GREEN}🎉 Your TrackBack system will be ready at:${NC}"
echo -e "${GREEN}   Frontend: http://localhost:3000${NC}"
echo -e "${GREEN}   Backend: http://localhost:8080${NC}"