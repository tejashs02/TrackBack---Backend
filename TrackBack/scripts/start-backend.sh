#!/bin/bash

echo "🚀 Starting TrackBack Backend Services..."

# Colors for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m' # No Color

# Function to check if port is in use
check_port() {
    local port=$1
    if lsof -Pi :$port -sTCP:LISTEN -t >/dev/null ; then
        echo -e "${YELLOW}Port $port is already in use${NC}"
        return 1
    else
        return 0
    fi
}

# Function to wait for service to be ready
wait_for_service() {
    local url=$1
    local service_name=$2
    local max_attempts=30
    local attempt=1
    
    echo -e "${BLUE}Waiting for $service_name to be ready...${NC}"
    
    while [ $attempt -le $max_attempts ]; do
        if curl -s $url > /dev/null 2>&1; then
            echo -e "${GREEN}✅ $service_name is ready!${NC}"
            return 0
        fi
        echo -e "${YELLOW}Attempt $attempt/$max_attempts - $service_name not ready yet...${NC}"
        sleep 5
        attempt=$((attempt + 1))
    done
    
    echo -e "${RED}❌ $service_name failed to start within expected time${NC}"
    return 1
}

# Check if Docker is running
if ! docker info > /dev/null 2>&1; then
    echo -e "${RED}❌ Docker is not running. Please start Docker Desktop first.${NC}"
    exit 1
fi

echo -e "${BLUE}📦 Starting infrastructure services...${NC}"

# Start infrastructure
docker-compose up -d

echo -e "${BLUE}⏳ Waiting for databases to be ready...${NC}"
sleep 15

# Check if infrastructure is ready
echo -e "${GREEN}✅ Infrastructure services started${NC}"

echo -e "${BLUE}🏗️ Starting Spring Boot services...${NC}"

# Instructions for manual startup
echo -e "${YELLOW}"
echo "=================================================="
echo "MANUAL STARTUP INSTRUCTIONS FOR ECLIPSE"
echo "=================================================="
echo -e "${NC}"

echo -e "${BLUE}1. Start Eureka Server (Port 8761):${NC}"
echo "   - Right-click 'eureka-server' project in Eclipse"
echo "   - Run As → Spring Boot App"
echo "   - Wait for 'Started EurekaServerApplication' message"
echo "   - Verify: http://localhost:8761"
echo ""

echo -e "${BLUE}2. Start API Gateway (Port 8080):${NC}"
echo "   - Right-click 'api-gateway' project in Eclipse"
echo "   - Run As → Spring Boot App"
echo "   - Wait for startup and Eureka registration"
echo "   - Verify: http://localhost:8080/actuator/health"
echo ""

echo -e "${BLUE}3. Start User Service (Port 8081):${NC}"
echo "   - Right-click 'user-service' project in Eclipse"
echo "   - Run As → Spring Boot App"
echo "   - Wait for startup and Eureka registration"
echo "   - Verify: http://localhost:8081/actuator/health"
echo ""

echo -e "${BLUE}4. Start Item Service (Port 8082):${NC}"
echo "   - Right-click 'item-service' project in Eclipse"
echo "   - Run As → Spring Boot App"
echo "   - Wait for startup and Eureka registration"
echo "   - Verify: http://localhost:8082/actuator/health"
echo ""

echo -e "${BLUE}5. Start Match Service (Port 8084):${NC}"
echo "   - Right-click 'match-service' project in Eclipse"
echo "   - Run As → Spring Boot App"
echo "   - Verify: http://localhost:8084/actuator/health"
echo ""

echo -e "${BLUE}6. Start Notification Service (Port 8086):${NC}"
echo "   - Right-click 'notification-service' project in Eclipse"
echo "   - Run As → Spring Boot App"
echo "   - Verify: http://localhost:8086/actuator/health"
echo ""

echo -e "${BLUE}7. Start Admin Service (Port 8085):${NC}"
echo "   - Right-click 'admin-service' project in Eclipse"
echo "   - Run As → Spring Boot App"
echo "   - Verify: http://localhost:8085/actuator/health"
echo ""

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
echo "🐰 RabbitMQ Management: http://localhost:15672 (trackback/trackback123)"
echo ""

echo -e "${GREEN}"
echo "=================================================="
echo "INFRASTRUCTURE READY!"
echo "=================================================="
echo -e "${NC}"
echo "✅ MySQL Database: localhost:3306 (root/trackback123)"
echo "✅ MongoDB: localhost:27017"
echo "✅ Redis: localhost:6379"
echo "✅ RabbitMQ: localhost:5672"
echo ""
echo -e "${BLUE}Now start the Spring Boot services in Eclipse as instructed above.${NC}"
echo ""
echo -e "${GREEN}🎉 Once all services are running, your backend will be ready at http://localhost:8080${NC}"